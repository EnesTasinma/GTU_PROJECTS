#ifndef SPREADSHEET_NAVIGATOR_H
#define SPREADSHEET_NAVIGATOR_H

#include "Spreadsheet.h"
#include "AnsiTerminal.h"

/**
 * Class responsible for navigating and interacting with the Spreadsheet.
 */
class SpreadsheetNavigator {
private:
    Spreadsheet& spreadsheet; // Reference to the spreadsheet to manage
    AnsiTerminal& terminal;   // Reference to the terminal interface
    int currentRow;           // Current row position in the spreadsheet
    int currentCol;           // Current column position in the spreadsheet

public:
    /**
     * Constructor: Initializes the navigator with a given spreadsheet and terminal interface.
     *  sheet Reference to the Spreadsheet object to manage.
     *  term Reference to the AnsiTerminal object for UI interaction.
     */
    SpreadsheetNavigator(Spreadsheet& sheet, AnsiTerminal& term);

    /**
     * Converts a column index to its corresponding label (e.g., 0 -> "A", 27 -> "AB").
     *  col The column index as an integer.
     * returns The corresponding column label as a string.
     */
    // std::string columnToLabel(int col) const;

    /**
     * Starts the navigation loop, allowing the user to interact with the spreadsheet.
     * Users can move through cells, edit values, and quit the interface.
     */
    void navigate();
};

#endif // SPREADSHEET_NAVIGATOR_H
