#ifndef CSVHANDLER_H
#define CSVHANDLER_H

#include "Spreadsheet.h"
#include <fstream>
#include <sstream>
#include <string>
#include <vector>

/**
 * @brief Utility class for handling CSV file operations with a spreadsheet.
 * 
 * The CSVHandler class provides static methods to save the contents of a spreadsheet
 * to a CSV file and to load data from a CSV file into a spreadsheet.
 */
class CSVHandler {
public:
    /**
     * @brief Saves the contents of a spreadsheet to a CSV file.
     * 
     * This method saves both cell values and formulas to the specified file.
     * If a cell contains a formula, the formula is saved instead of the evaluated result.
     * 
     * @param sheet The spreadsheet to save.
     * @param filename The name of the file to save the spreadsheet to.
     * @throws std::runtime_error If the file cannot be opened for writing.
     */
    static void saveToCSV(const Spreadsheet::Spreadsheet& sheet, const std::string& filename);

    /**
     * @brief Loads the contents of a CSV file into a spreadsheet.
     * 
     * This method populates the spreadsheet with data from the specified CSV file.
     * It automatically detects and sets formulas or values based on the content of each cell.
     * After loading, it recalculates all formulas in the spreadsheet.
     * 
     * @param sheet The spreadsheet to populate with data.
     * @param filename The name of the file to load the data from.
     * @throws std::runtime_error If the file cannot be opened for reading or if the CSV structure exceeds the spreadsheet size.
     */
    static void loadFromCSV(Spreadsheet::Spreadsheet& sheet, const std::string& filename);
};

#endif // CSVHANDLER_H
