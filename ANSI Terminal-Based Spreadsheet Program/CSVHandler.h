#ifndef CSVHANDLER_H
#define CSVHANDLER_H

#include "Spreadsheet.h"
#include <fstream>
#include <sstream>
#include <string>
#include <vector>

class CSVHandler {
public:
    static void saveToCSV(const Spreadsheet& sheet, const std::string& filename);
    static void loadFromCSV(Spreadsheet& sheet, const std::string& filename);
};

#endif
