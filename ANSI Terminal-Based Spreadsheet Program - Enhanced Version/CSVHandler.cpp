#include "CSVHandler.h"
#include <iostream>
#include <stdexcept>
#include <fstream>
#include <sstream>
#include <iomanip>


/**
 * Saves the contents of the spreadsheet to a CSV file.
 * This includes both cell values and formulas. If a cell contains a formula,
 * the formula is saved instead of the calculated value.
 */
void CSVHandler::saveToCSV(const Spreadsheet::Spreadsheet& sheet, const std::string& filename) {
    std::ofstream outFile(filename);
    if (!outFile) {
        throw std::runtime_error("Failed to open file for writing: " + filename);
    }

    for (int row = 0; row < sheet.getRowCount(); ++row) {
        for (int col = 0; col < sheet.getColCount(); ++col) {
            std::string cellFormula = sheet.getCellFormula(row, col);
            std::string cellValue = sheet.getCell(row, col);

            // Save the formula if it exists; otherwise, save the value
            if (!cellFormula.empty()) {
                outFile << cellFormula;
            } else {
                outFile << cellValue;
            }

            if (col < sheet.getColCount() - 1) {
                outFile << ","; // Add a comma between cells
            }
        }
        outFile << "\n"; // Move to the next line at the end of the row
    }

    outFile.close();
    std::cout << "Spreadsheet saved to " << filename << std::endl;
}


/**
 * Loads the contents of a CSV file into the spreadsheet.
 * Automatically detects and sets formulas or values based on the content.
 */
void CSVHandler::loadFromCSV(Spreadsheet::Spreadsheet& sheet, const std::string& filename) {
    std::ifstream inFile(filename);
    if (!inFile) {
        throw std::runtime_error("Failed to open file for reading: " + filename);
    }

    std::string line;
    size_t row = 0;

    while (std::getline(inFile, line)) {
        std::stringstream ss(line);
        std::string cell;
        size_t col = 0;

        while (std::getline(ss, cell, ',')) {
            try {
                // If the cell starts with '=', treat it as a formula
                if (!cell.empty() && cell[0] == '=') {
                    sheet.setCell(row, col, cell); // Save as a formula
                } else {
                    sheet.setCell(row, col, cell); // Save as a regular cell value
                }
            } catch (const std::exception& e) {
                std::cerr << "Invalid cell at (" << row + 1 << "," << col + 1 << "): " << e.what() << std::endl;
            }

            ++col;
        }
        ++row;
    }

    inFile.close();

    // Recalculate all formulas in the spreadsheet after loading
    sheet.updateFormulas();
}

