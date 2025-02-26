#include "CSVHandler.h"
#include <iostream>
#include <stdexcept>

/**
 * Saves the contents of the spreadsheet to a CSV file.
 * This includes both cell values and formulas. If a cell contains a formula,
 * the formula is saved instead of the calculated value.
 * 
 *  sheet The spreadsheet to save.
 *  filename The name of the file to save the spreadsheet to.
 * throws std::runtime_error If the file cannot be opened for writing.
 */
void CSVHandler::saveToCSV(const Spreadsheet& sheet, const std::string& filename) {
    std::ofstream outFile(filename);
    if (!outFile) {
        throw std::runtime_error("Failed to open file for writing: " + filename);
    }

    for (int row = 0; row < sheet.getRowCount(); ++row) {
        for (int col = 0; col < sheet.getColCount(); ++col) {
            std::string cellValue = sheet.getCell(row, col);
            std::string cellFormula = sheet.getCellFormula(row, col);

            // If the cell contains a formula, save the formula instead of the value.
            if (!cellFormula.empty()) {
                cellValue = cellFormula;
            }

            // Escape cells containing special characters like commas or quotes.
            if (cellValue.find(',') != std::string::npos || cellValue.find('"') != std::string::npos) {
                cellValue = "\"" + cellValue + "\"";
            }

            outFile << cellValue;
            if (col < sheet.getColCount() - 1) {
                outFile << ","; // Add a comma between cells.
            }
        }
        outFile << "\n"; // Move to the next line at the end of the row.
    }

    outFile.close();
    std::cout << "Spreadsheet saved to " << filename << std::endl;
}

/**
 * Loads the contents of a CSV file into the spreadsheet.
 * Automatically detects and sets formulas or values based on the content.
 * Recalculates all formulas after loading.
 * 
 *  sheet The spreadsheet to populate with data.
 *  filename The name of the file to load the data from.
 * throws std::runtime_error If the file cannot be opened for reading
 *                            or if the CSV structure exceeds the spreadsheet size.
 */
void CSVHandler::loadFromCSV(Spreadsheet& sheet, const std::string& filename) {
    std::ifstream inFile(filename);
    if (!inFile) {
        throw std::runtime_error("Failed to open file for reading: " + filename);
    }

    std::string line;
    int row = 0;

    // Read the file line by line
    while (std::getline(inFile, line)) {
        std::stringstream ss(line);
        std::string cell;
        int col = 0;

        // Split each line into individual cells by commas
        while (std::getline(ss, cell, ',')) {
            // If the cell is enclosed in quotes, remove the quotes.
            if (!cell.empty() && cell.front() == '"' && cell.back() == '"') {
                cell = cell.substr(1, cell.size() - 2);
            }

            try {
                // If the cell starts with '=', treat it as a formula.
                if (!cell.empty() && cell[0] == '=') {
                    sheet.setCell(row, col, cell); // Save as a formula.
                } else {
                    sheet.setCell(row, col, cell); // Save as a regular cell value.
                }
            } catch (const std::exception& e) {
                std::cerr << "Invalid cell at (" << row + 1 << "," << col + 1 << "): " << e.what() << std::endl;
            }

            ++col;
        }
        ++row;
    }

    inFile.close();

    // Recalculate all formulas in the spreadsheet after loading.
    sheet.updateFormulas();

}