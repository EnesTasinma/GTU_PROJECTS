#ifndef SPREADSHEET_H
#define SPREADSHEET_H

#include <vector>
#include <string>
#include <iostream>
#include "Cell.h"
#include <map>

class Spreadsheet {
private:
    std::vector<std::vector<Cell>> grid; // 2D hücre grid'i
    int rowCount; // Satır sayısı
    int colCount; // Sütun sayısı

    // Helper methods for parsing and evaluation
    std::vector<std::string> parseFormula(const std::string &formula);
    double evaluateExpression(const std::vector<std::string> &tokens);
    double applyFunction(const std::string &func, const std::string &range);

    // Helper to convert cell references (e.g., A1) to numeric indices
    std::pair<size_t, size_t> parseCellReference(const std::string &ref);

    // Helper to handle ranges (e.g., A1..A3)
    std::vector<std::pair<size_t, size_t>> parseRange(const std::string &range);

public:
    // Kurucu
    Spreadsheet(int rows, int cols);

    void updateFormulas();
    
    int getRowCount() const{    return rowCount;} // Satır sayısını döner
    int getColCount() const{    return colCount;}// Sütun sayısını döner
    std::string getCellFormula(int currRow, int currCol) const{ return grid[currRow][currCol].getFormula();}

    // Hücreye veri ekler
    void setCell(int row, int col, const std::string& value);

    // Hücre içeriğini döner
    std::string getCell(int row, int col) const;

    std::string columnToLabel(int col) const;

    // Tabloyu terminalde görüntüler
    void display() const;

    // Geçerli hücre referansını kontrol eder
    bool isValidCell(const std::string& reference) const;

    void resize(int newRows, int newCols);

    std::string evaluate(const std::string &formula);
};

#endif // SPREADSHEET_H
