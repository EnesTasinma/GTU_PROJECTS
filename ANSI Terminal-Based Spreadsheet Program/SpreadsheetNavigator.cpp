#include "SpreadsheetNavigator.h"
#include "CSVHandler.h"
#include <iostream>
#include <iomanip>

/**
 * Constructor: Initializes the SpreadsheetNavigator with a reference to a spreadsheet
 * and a terminal interface.
 *  sheet Reference to the Spreadsheet object.
 *  term Reference to the AnsiTerminal object for user interaction.
 */
SpreadsheetNavigator::SpreadsheetNavigator(Spreadsheet& sheet, AnsiTerminal& term)
    : spreadsheet(sheet), terminal(term), currentRow(0), currentCol(0) {}

/**
 * Converts a column index into its corresponding label (e.g., 0 -> "A", 27 -> "AA").
 * Handles multi-character column labels beyond "Z".
 *  col The column index as an integer.
 * returns The corresponding column label as a string.
 */

/*std::string SpreadsheetNavigator::columnToLabel(int col) const {
    std::string label;
    while (col >= 0) {
        label = static_cast<char>('A' + (col % 26)) + label; // Map 0-25 to 'A'-'Z'
        col = (col / 26) - 1; // Move to the next significant digit
    }
    return label;
}
*/


/**
 * Starts the navigation interface for the spreadsheet.
 * The user can move between cells, edit values, or exit the interface.
 */
void SpreadsheetNavigator::navigate() {
    const int cellWidth = 10; // Width for each cell display
    while (true) {
        terminal.clearScreen(); // Clear the terminal screen

        // Display the name and value of the active cell
        std::string activeCellName = spreadsheet.columnToLabel(currentCol) + std::to_string(currentRow + 1);
        std::string activeCellValue = spreadsheet.getCell(currentRow, currentCol);

        std::cout << "\nCell: " << activeCellName << "\n";
        std::cout << "Value: " << (activeCellValue.empty() ? " " : activeCellValue) << "\n\n";

        // Print column headers
        std::cout << "     "; // Initial spacing
        for (int c = 0; c < spreadsheet.getColCount(); ++c) {
            std::cout << std::setw(cellWidth) << spreadsheet.columnToLabel(c); // Column labels (e.g., A, B, ..., AA)
        }
        std::cout << "\n";

        // Print rows with cells
        for (int r = 0; r < spreadsheet.getRowCount(); ++r) {
            std::cout << std::setw(4) << r + 1 << " "; // Row numbers
            for (int c = 0; c < spreadsheet.getColCount(); ++c) {
                if (r == currentRow && c == currentCol) {
                    std::cout << "|" << std::setw(cellWidth - 1) << "[X]"; // Highlight the active cell
                } else {
                    std::string value = spreadsheet.getCell(r, c); // Get cell value
                    if (value.empty()) value = " "; // Empty cells are displayed as a blank space
                    
                    if(value.length() >= 7){
                        std::cout << "|" << std::setw(1);
                        for(int i = 0; i < 7; i++) std::cout << value[i];
                        std::cout << "..";
                    }
                    else
                        std::cout << "|" << std::setw(cellWidth - 1) << value;
                }
            }
            std::cout << "|\n";

            // Print horizontal lines separating rows
            std::cout << "     ";
            for (int c = 0; c < spreadsheet.getColCount(); ++c) {
                std::cout << "+" << std::string(cellWidth - 1, '-');
            }
            std::cout << "+\n";
        }

        // Display navigation and editing instructions
        std::cout << "\nYou can exit by pressing 'q' \n";

        char input = terminal.getSpecialKey();

        if (input == 'q') { // Exit the interface
            spreadsheet.display(); // Display the final spreadsheet before exiting
            std::cout << "\n\nWould you like to continue with another CSV file? (If yes pls enter 1 else enter 0): ";
            int cont;
            std::cin >> cont;
            std::cout  << cont << std::endl;
            if (cont == 1) {

                std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');

                std::string inputFile;
                std::cout << "Please enter file name (You have to write .csv): ";

                char ch;
                while (true) {
                    ch = std::cin.get(); // Read a character

                    if (ch == '\n') {
                        break; // Finish input on Enter key
                    } else if (ch == '\b' || ch == 127) { // Handle backspace
                        if (!inputFile.empty()) {
                            inputFile.pop_back();
                            std::cout << "\b \b"; // Erase character visually
                        }
                    } else if (std::isprint(ch)) { // Append printable characters
                        inputFile += ch;
                        std::cout << ch; // Display character
                    }
                }

                int rowCount = 0;
                int colCount = 0;
                try {
                    std::ifstream file(inputFile);
                    if (!file.is_open()) {
                        throw std::runtime_error("Unable to open file: " + inputFile);
                    }

                    std::string line;
                    while (std::getline(file, line)) {
                        rowCount++;
                        std::stringstream ss(line);
                        std::string cell;
                        int colsInRow = 0;
                        while (std::getline(ss, cell, ',')) {
                            colsInRow++;
                        }
                        colCount = std::max(colCount, colsInRow); // Update the max column count
                    }
                    file.close();
                } catch (const std::exception &e) {
                    std::cerr << "\nError while determining file dimensions: " << e.what() << std::endl;
                    return;
                }

                Spreadsheet newSheet(rowCount, colCount); // Create a new empty 12x12 spreadsheet
                try {
                    CSVHandler::loadFromCSV(newSheet, inputFile);
                    // Navigate the newly loaded spreadsheet
                    SpreadsheetNavigator newNVG(newSheet, terminal);
                    newNVG.navigate();

                    // Display the loaded spreadsheet
                    // newSheet.display();
                    break;
                } catch (const std::exception &e) {
                    std::cerr << "\nError while loading from CSV: " << e.what() << std::endl;
                }
            }
            else if(cont == 0){
                std::cout << "Exiting program! See you later again!\n";
                break;
            }
            else { 
            std::cout << "Invalid Argument! But we are more inteligent than you. Next time read explanation! Exiting program! \n";
            break;
            }
        } else if (input == 'U' && currentRow > 0) { // Move up
            currentRow--;
        } else if (input == 'D') { // Move down
            if (currentRow < spreadsheet.getRowCount() - 1) {
                currentRow++;
            } else {
                // Add 3 additional rows when at the bottom border
                spreadsheet.resize(spreadsheet.getRowCount() + 3, spreadsheet.getColCount());
                currentRow++; // Move to the newly added row
            }
        } else if (input == 'L' && currentCol > 0) { // Move left
            currentCol--;
        } else if (input == 'R') { // Move right
            if (currentCol < spreadsheet.getColCount() - 1) {
                currentCol++;
            } else {
                // Add 3 additional columns when at the right border
                spreadsheet.resize(spreadsheet.getRowCount(), spreadsheet.getColCount() + 3);
                currentCol++; // Move to the newly added column
            }
        } else if (input == '>') {
            std::string outputFile;
            std::cout << "Please enter file name (You have to write .csv): ";

            char ch;
            while (true) {
                ch = std::cin.get(); // Read a character
                if (ch == '\n') {
                break; // Finish input on Enter key
                } else if (ch == '\b' || ch == 127) { // Handle backspace
                    if (!outputFile.empty()) {
                        outputFile.pop_back();
                        std::cout << "\b \b"; // Erase character visually
                        }
                } else if (std::isprint(ch)) { // Append printable characters
                    outputFile += ch;
                    std::cout << ch; // Display character
                }
            }
            try {
                CSVHandler::saveToCSV(spreadsheet, outputFile);
            } catch (const std::exception &e) {
                std::cerr << "\nError while saving to CSV: " << e.what() << std::endl;
            }
        }
        else { 
            // Handle value input for the active cell
            std::string value(1, input); // Start with the first character input
            char ch;
            std::cout << "Enter value:(Finishes by enter key) " << input;

            while (true) {
                ch = std::cin.get(); // Read subsequent characters
                if (ch == '\n') break; // Finish input on Enter key
                else if (ch == '\b' || ch == 127) { // Handle backspace
                    if (!value.empty()) {
                        value.pop_back();
                        std::cout << "\b \b"; // Erase the character visually
                    }
                } else if (std::isprint(ch)) { // Append printable characters
                    value += ch;
                    std::cout << ch;
                }
            }
            spreadsheet.setCell(currentRow, currentCol, value); // Set the cell value
            spreadsheet.updateFormulas(); // Recalculate formulas
        }
    }
}
