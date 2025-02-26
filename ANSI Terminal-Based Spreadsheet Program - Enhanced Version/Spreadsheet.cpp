#include "Spreadsheet.h"
#include <iostream>
#include <iomanip>
#include <sstream>
#include <stdexcept>
#include <cctype>
#include <cmath>     // For math functions like sqrt
#include <numeric>   // For accumulate function
#include <stack>     // For formula evaluation

using namespace CellNS;

namespace Spreadsheet{
// Constructor
Spreadsheet::Spreadsheet(size_t rows, size_t cols)
    : grid(rows, cols), rowCount(rows), colCount(cols) {
    // Initialize the grid with null smart pointers
    for (size_t row = 0; row < rows; ++row) {
        for (size_t col = 0; col < cols; ++col) {
            grid(row, col) = std::make_unique<StringValueCell>(""); // Default to empty string cells
        }
    }
}

// Sets a value in a cell
void Spreadsheet::setCell(size_t row, size_t col, const std::string &value) {
    if (row >= rowCount || col >= colCount) {
        throw std::runtime_error("Cell position out of range!");
    }
    if (value[0] == '=') { // Formula
        grid(row, col) = std::make_unique<FormulaCell>(value);
    } else {
        try {
            // Attempt to validate as an integer
            size_t pos = 0;
            std::stoi(value, &pos);
            if (pos == value.length()) { // Ensure entire string is a valid integer
                grid(row, col) = std::make_unique<IntValueCell>(value);
                return;
            }
        } catch (const std::invalid_argument &) {
            // Not an integer, continue to check for double
        } catch (const std::out_of_range &) {
            // Integer value out of range, fallback to double or string
        }

        try {
            // Attempt to validate as a double
            std::stod(value); // Check if the value can be a double
            grid(row, col) = std::make_unique<DoubleValueCell>(value);
        } catch (const std::invalid_argument &) {
            // Not a number, store as a string
            grid(row, col) = std::make_unique<StringValueCell>(value);
        }
    }
}


// Gets the value of a cell
std::string Spreadsheet::getCell(size_t row, size_t col) const {
    if (row >= rowCount || col >= colCount) {
        throw std::runtime_error("Cell position out of range!");
    }
    return grid(row, col)->getValue();
}


// Implementation of getCellFormula
std::string Spreadsheet::getCellFormula(size_t row, size_t col) const {
    if (row >= rowCount || col >= colCount) {
        throw std::runtime_error("Cell position out of range!");
    }

    // Check if the cell is a FormulaCell
    auto& cell = grid(row, col);
    auto formulaCell = dynamic_cast<FormulaCell*>(cell.get());
    if (formulaCell) {
        return formulaCell->getFormula(); // Return the formula content
    }

    // If not a FormulaCell, return an empty string
    return "";
}

// Helper method implementations
std::string Spreadsheet::columnToLabel(int col) const {
    std::string label;
    while (col >= 0) {
        label = static_cast<char>('A' + (col % 26)) + label; // Map 0-25 to 'A'-'Z'
        col = (col / 26) - 1; // Move to the next significant digit
    }
    return label;
}


// Display the spreadsheet in the terminal
void Spreadsheet::display() const {

    // Display column headers
    std::cout << std::setw(5) << " ";
    for (size_t col = 0; col < colCount; ++col) {
        std::string colName = columnToLabel(col);
        std::cout << std::setw(10) << colName;
    }
    std::cout << std::endl;

    // Display row headers and cell contents
    for (size_t row = 0; row < rowCount; ++row) {
        std::cout << std::setw(5) << (row + 1); // Row numbers
        for (size_t col = 0; col < colCount; ++col) {
            std::string value = grid(row, col)->getValue();
            if (value.length() > 10) {
                value = value.substr(0, 7) + ".."; // Truncate if too long
            }
            std::cout << std::setw(10) << value;
        }
        std::cout << std::endl;
    }
}

void Spreadsheet::resize(size_t newRows, size_t newCols) {

    Dynamic2DArray<std::unique_ptr<CellNS::Cell>> newGrid(newRows, newCols);

    for (size_t row = 0; row < newRows; ++row) {
        for (size_t col = 0; col < newCols; ++col) {
            if (!newGrid(row, col)) {
                try {
                    newGrid(row, col) = std::make_unique<StringValueCell>("");
                } catch (const std::exception& e) {
                    std::cerr << "Error initializing cell (" << row << "," << col << "): " << e.what() << std::endl;
                }
            }
        }
    }


    // Copy existing cells
    for (size_t row = 0; row < rowCount; ++row) {
        for (size_t col = 0; col < colCount; ++col) {
            try {
                newGrid(row, col) = std::move(grid(row, col));
            } catch (const std::exception& e) {
                std::cerr << "Error copying cell (" << row << "," << col << "): " << e.what() << std::endl;
            }
        }
    }

    grid = std::move(newGrid);

    grid.setRows(newRows);
    grid.setCols(newCols);
    rowCount = newRows;
    colCount = newCols;

}



// Evaluate a formula and return the result as a string
std::string Spreadsheet::evaluate(const std::string &formula) {
    if (formula.empty() || formula[0] != '=') {
        throw std::runtime_error("Invalid formula: " + formula);
    }

    std::string body = formula.substr(1); // Remove '='
    auto tokens = parseFormula(body);     // Parse the formula into tokens
    double result = evaluateExpression(tokens);

    // Format the result with two decimal places
    std::ostringstream oss;
    oss << std::fixed << std::setprecision(2) << result;

    return oss.str();
}


// Parse a formula into tokens
std::vector<std::string> Spreadsheet::parseFormula(const std::string &formula) {
    std::vector<std::string> tokens;
    size_t i = 0;

    while (i < formula.size()) {
        if (std::isspace(formula[i])) {
            ++i; // Skip whitespace
            continue;
        }

        if (std::isalpha(formula[i])) {
            // Parse function names or cell references
            size_t start = i;
            while (i < formula.size() && (std::isalnum(formula[i]) || formula[i] == '.')) {
                ++i;
            }

            // Check for a function with parentheses
            if (i < formula.size() && formula[i] == '(') {
                // It's a function, extract the entire function with its arguments
                int parenCount = 1; // Track nested parentheses
                while (i < formula.size() && parenCount > 0) {
                    ++i;
                    if (formula[i] == '(') {
                        ++parenCount;
                    } else if (formula[i] == ')') {
                        --parenCount;
                    }
                }
                if (parenCount != 0) {
                    throw std::runtime_error("Mismatched parentheses in formula: " + formula);
                }
                tokens.push_back(formula.substr(start, i - start + 1)); // Include the function and arguments
                ++i;
            } else {
                // It's a cell reference
                tokens.push_back(formula.substr(start, i - start));
            }
        } else if (std::isdigit(formula[i]) || formula[i] == '.' || formula[i] == '-') {
            // Parse numeric values
            size_t start = i;
            while (i < formula.size() && (std::isdigit(formula[i]) || formula[i] == '.')) {
                ++i;
            }
            tokens.push_back(formula.substr(start, i - start));
        } else {
            // Parse single-character operators (+, -, *, /)
            tokens.push_back(std::string(1, formula[i]));
            ++i;
        }
    }

    return tokens;
}

// Evaluate parsed tokens as an expression
double Spreadsheet::evaluateExpression(const std::vector<std::string> &tokens) {
    std::stack<double> values;         // Stack for operand values
    std::stack<char> operators;        // Stack for operators

    auto applyOperator = [](double a, double b, char op) -> double {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': 
                if (b == 0) throw std::runtime_error("Division by zero");
                return a / b;
            default: throw std::runtime_error("Invalid operator");
        }
    };

    auto precedence = [](char op) -> int {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    };

    for (const auto &token : tokens) {
        if (std::isdigit(token[0]) || (token[0] == '-' && token.size() > 1)) {
            // Handle numeric values
            values.push(std::stod(token));
        } else if (std::isalpha(token[0])) {
            // Handle cell references or functions
            if (token.find("(") != std::string::npos) {
                // It's a function like SUM(B1..B3)
                size_t openParen = token.find("(");
                std::string func = token.substr(0, openParen);
                std::string args = token.substr(openParen + 1, token.size() - openParen - 2);
                values.push(applyFunction(func, args));
            } else {
                // It's a cell reference
                auto [row, col] = parseCellReference(token);
                std::string cellValue = getCell(row, col);
                if (!cellValue.empty()) {
                    try {
                        values.push(std::stod(cellValue));
                    } catch (const std::invalid_argument &) {
                        throw std::runtime_error("Invalid cell value: " + cellValue);
                    }
                } else {
                    throw std::runtime_error("Empty cell value at " + token);
                }
            }
        } else if (token == "+" || token == "-" || token == "*" || token == "/") {
            // Handle operators
            char currentOp = token[0];
            while (!operators.empty() && precedence(operators.top()) >= precedence(currentOp)) {
                double b = values.top(); values.pop();
                double a = values.top(); values.pop();
                values.push(applyOperator(a, b, operators.top()));
                operators.pop();
            }
            operators.push(currentOp);
        } else {
            throw std::runtime_error("Invalid token: " + token);
        }
    }

    // Apply remaining operators
    while (!operators.empty()) {
        double b = values.top(); values.pop();
        double a = values.top(); values.pop();
        values.push(applyOperator(a, b, operators.top()));
        operators.pop();
    }

    return values.top();
}

// Parse a cell reference like A1 into row and column indices
std::pair<size_t, size_t> Spreadsheet::parseCellReference(const std::string &ref) {
    if (ref.empty() || !std::isalpha(ref[0]) || ref.size() < 2) {
        throw std::runtime_error("Invalid cell reference: " + ref);
    }

    size_t col = ref[0] - 'A';
    size_t row = std::stoi(ref.substr(1)) - 1;
    return {row, col};
}

// Parse a range like A1..A3 into a list of cell indices
std::vector<std::pair<size_t, size_t>> Spreadsheet::parseRange(const std::string &range) {
    auto pos = range.find("..");
    if (pos == std::string::npos) {
        throw std::runtime_error("Invalid range format: " + range);
    }

    auto start = parseCellReference(range.substr(0, pos));
    auto end = parseCellReference(range.substr(pos + 2));

    if (start.first > end.first || start.second > end.second) {
        throw std::runtime_error("Invalid range: Start cell is greater than end cell");
    }

    std::vector<std::pair<size_t, size_t>> cells;
    for (size_t r = start.first; r <= end.first; ++r) {
        for (size_t c = start.second; c <= end.second; ++c) {
            cells.emplace_back(r, c);
        }
    }

    return cells;
}

// Apply a function like SUM, MIN, MAX to a range
double Spreadsheet::applyFunction(const std::string &func, const std::string &range) {
    // Ensure range is valid and parse it
    auto cells = parseRange(range);
    std::vector<double> values;

    // Iterate through each cell in the range
    for (const auto &[row, col] : cells) {
        std::string cellValue = getCell(row, col);
        if (!cellValue.empty()) {
            try {
                values.push_back(std::stod(cellValue)); // Convert valid numeric values
            } catch (const std::invalid_argument &) {
                // Skip non-numeric cells
                std::cerr << "Warning: Non-numeric cell value skipped in range " << range << std::endl;
            }
        }
    }

    // Check for valid values
    if (values.empty()) {
        throw std::runtime_error("Invalid range: No numeric values found in " + range);
    }

    // Perform the requested function
    if (func == "SUM") {
        return std::accumulate(values.begin(), values.end(), 0.0);
    } else if (func == "MIN") {
        return *std::min_element(values.begin(), values.end());
    } else if (func == "MAX") {
        return *std::max_element(values.begin(), values.end());
    } else if (func == "AVER") {
        return std::accumulate(values.begin(), values.end(), 0.0) / values.size();
    } else if (func == "STDDEV") {
        double mean = std::accumulate(values.begin(), values.end(), 0.0) / values.size();
        double variance = std::accumulate(values.begin(), values.end(), 0.0,
                                          [mean](double acc, double v) { return acc + (v - mean) * (v - mean); });
        return std::sqrt(variance / values.size());
    }

    throw std::runtime_error("Unknown function: " + func);
}

// Updates all formulas in the spreadsheet
void Spreadsheet::updateFormulas() {
    for (size_t row = 0; row < rowCount; ++row) {
        for (size_t col = 0; col < colCount; ++col) {
            auto* formulaCell = dynamic_cast<FormulaCell*>(grid(row, col).get());
            if (formulaCell) {
                std::string formula = formulaCell->getFormula(); // Retrieve the raw formula
                try {
                    std::string result = evaluate(formula);        // Evaluate the formula
                    formulaCell->setCachedValue(result);          // Update the cached value
                } catch (const std::exception& e) {
                    std::cerr << "Error evaluating formula: " << formula << " - " << e.what() << std::endl;
                }
            }
        }
    }
}

}


