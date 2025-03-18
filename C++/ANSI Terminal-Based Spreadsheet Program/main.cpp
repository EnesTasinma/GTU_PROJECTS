#include "Spreadsheet.h"
#include "SpreadsheetNavigator.h"
#include "AnsiTerminal.h"
#include "CSVHandler.h" // Include CSVHandler for saving and loading spreadsheets
#include <iostream>

/**
 * A main function to demonstrate the use of the spreadsheet and its navigation functionality.
 * The user can interact with the spreadsheet using terminal-based navigation.
 * Optionally, the spreadsheet can be saved to and loaded from a CSV file.
 */
void testSpreadsheetNavigator() {

    AnsiTerminal terminal;

    std::cout << "Do you want to load from csv file or do you want to create from zero?\n"
              << "Enter 1 to load, enter 2 to create from zero: ";
    
    int choice;
    std::cin >> choice;
    std::cout << choice << std::endl;
    if(choice == 1){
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

                Spreadsheet::Spreadsheet newSheet(rowCount, colCount); // Create a new empty 12x12 spreadsheet
                try {
                    CSVHandler::loadFromCSV(newSheet, inputFile);
                    // Navigate the newly loaded spreadsheet
                    SpreadsheetNavigator newNVG(newSheet, terminal);
                    newNVG.navigate();

                    // Display the loaded spreadsheet
                    // newSheet.display();
                } catch (const std::exception &e) {
                    std::cerr << "\nError while loading from CSV: " << e.what() << std::endl;
                }
    }
    else if(choice == 2){
        int row, column;
        std::cout << "Enter row number: ";
        std::cin >> row;
        std::cout << row << std::endl;
        std::cout << "Enter column number: ";
        std::cin >> column;
        std::cout << column;

        std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
        try
        {
            Spreadsheet::Spreadsheet sheet(row, column); // Initialize spreadsheet
            SpreadsheetNavigator navigator(sheet, terminal); // Link the spreadsheet with a terminal navigator
            navigator.navigate();
        }
        catch(const std::exception& e)
        {
            std::cerr << e.what() << '\n';
        }
    }
    else    std::cerr << "Invalid Argument!Please rerun code! Exiting program...";

}



int main() {
    testSpreadsheetNavigator(); // Call the test function

    return 0;
}