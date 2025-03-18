#ifndef SPREADSHEET_NAVIGATOR_H
#define SPREADSHEET_NAVIGATOR_H

#include "Spreadsheet.h"
#include "AnsiTerminal.h"

/**
 * @brief Class responsible for navigating and interacting with the spreadsheet.
 * 
 * The SpreadsheetNavigator class provides terminal-based navigation for a spreadsheet.
 * Users can move through cells, edit values, and quit the interface using the terminal.
 */
class SpreadsheetNavigator {
private:
    Spreadsheet::Spreadsheet& spreadsheet; ///< Reference to the spreadsheet to manage.
    AnsiTerminal& terminal;                ///< Reference to the terminal interface.
    int currentRow;                        ///< Current row position in the spreadsheet.
    int currentCol;                        ///< Current column position in the spreadsheet.

public:
    /**
     * @brief Constructor to initialize the navigator with a given spreadsheet and terminal interface.
     * 
     * @param sheet Reference to the Spreadsheet object to manage.
     * @param term Reference to the AnsiTerminal object for UI interaction.
     */
    SpreadsheetNavigator(Spreadsheet::Spreadsheet& sheet, AnsiTerminal& term);

    /**
     * @brief Starts the navigation loop, allowing the user to interact with the spreadsheet.
     * 
     * Users can move through cells using arrow keys, edit cell values, and quit the interface by pressing 'q'.
     * The terminal is used for both input and output.
     */
    void navigate();
};

#endif // SPREADSHEET_NAVIGATOR_H
