#ifndef SPREADSHEET_H
#define SPREADSHEET_H

#include <string>
#include <iostream>
#include <memory> // For smart pointers
#include "Cell.h"

namespace Spreadsheet {

/**
 * @brief A dynamic 2D array implementation using pointers.
 * 
 * This class provides a dynamically resizable 2D array using raw pointers for
 * internal storage. It supports move semantics to efficiently transfer ownership.
 * 
 * @tparam T The type of elements stored in the 2D array.
 */
template <typename T>
class Dynamic2DArray {
private:
    T** data; ///< Pointer to the array of row pointers.
    size_t rows; ///< Number of rows in the array.
    size_t cols; ///< Number of columns in the array.

public:
    /**
     * @brief Constructs a dynamic 2D array with the given dimensions.
     * 
     * Initializes all elements to their default values.
     * 
     * @param rows Number of rows in the array.
     * @param cols Number of columns in the array.
     */
    Dynamic2DArray(size_t rows, size_t cols)
        : rows(rows), cols(cols) {
        data = new T*[rows];
        for (size_t i = 0; i < rows; ++i) {
            data[i] = new T[cols](); // Initialize with default values
        }
    }

    /**
     * @brief Destructor to free the dynamically allocated memory.
     */
    ~Dynamic2DArray() {
        for (size_t i = 0; i < rows; ++i) {
            delete[] data[i];
        }
        delete[] data;
    }

    /**
     * @brief Move constructor to transfer ownership of resources from another array.
     * 
     * @param other The other Dynamic2DArray to move from.
     */
    Dynamic2DArray(Dynamic2DArray&& other) noexcept
        : data(nullptr), rows(0), cols(0) {
        // Transfer ownership of resources
        data = other.data;
        rows = other.rows;
        cols = other.cols;

        // Leave the source object in a valid but empty state
        other.data = nullptr;
        other.rows = 0;
        other.cols = 0;
    }

    /**
     * @brief Move assignment operator to transfer ownership of resources.
     * 
     * Frees existing resources and transfers ownership from another array.
     * 
     * @param other The other Dynamic2DArray to move from.
     * @return Dynamic2DArray& Reference to the current object.
     */
    Dynamic2DArray& operator=(Dynamic2DArray&& other) noexcept {
        if (this != &other) {
            // Free existing resources
            for (size_t i = 0; i < rows; ++i) {
                delete[] data[i];
            }
            delete[] data;

            // Transfer ownership of resources
            data = other.data;
            rows = other.rows;
            cols = other.cols;

            // Leave the source object in a valid but empty state
            other.data = nullptr;
            other.rows = 0;
            other.cols = 0;
        }
        return *this;
    }

    /**
     * @brief Accesses an element of the array.
     * 
     * Throws an exception if the access is out of bounds.
     * 
     * @param row Row index of the element.
     * @param col Column index of the element.
     * @return T& Reference to the element.
     */
    T& operator()(size_t row, size_t col) {
        if (row >= rows || col >= cols) {
            throw std::out_of_range("Invalid access in Dynamic2DArray1");
        }
        return data[row][col];
    }

    /**
     * @brief Accesses an element of the array (const version).
     * 
     * Throws an exception if the access is out of bounds.
     * 
     * @param row Row index of the element.
     * @param col Column index of the element.
     * @return const T& Const reference to the element.
     */
    const T& operator()(size_t row, size_t col) const {
        if (row >= rows || col >= cols) {
            throw std::out_of_range("Invalid access in Dynamic2DArray2");
        }
        return data[row][col];
    }

    /**
     * @brief Gets the number of rows in the array.
     * @return size_t Number of rows.
     */
    size_t getRows() const { return rows; }

    /**
     * @brief Gets the number of columns in the array.
     * @return size_t Number of columns.
     */
    size_t getCols() const { return cols; }

    /**
     * @brief Sets the number of rows in the array.
     * @param NewR New number of rows.
     */
    void setRows(size_t NewR) { rows = NewR; }

    /**
     * @brief Sets the number of columns in the array.
     * @param NewC New number of columns.
     */
    void setCols(size_t NewC) { cols = NewC; }
};

/**
 * @brief The Spreadsheet class provides a grid of cells for managing data and formulas.
 */
class Spreadsheet {
private:
    Dynamic2DArray<std::unique_ptr<CellNS::Cell>> grid; ///< The grid of cells.
    size_t rowCount; ///< Number of rows in the spreadsheet.
    size_t colCount; ///< Number of columns in the spreadsheet.

    std::vector<std::string> parseFormula(const std::string &formula);
    double evaluateExpression(const std::vector<std::string> &tokens);
    double applyFunction(const std::string &func, const std::string &range);
    std::pair<size_t, size_t> parseCellReference(const std::string &ref);
    std::vector<std::pair<size_t, size_t>> parseRange(const std::string &range);

public:
    Spreadsheet(size_t rows, size_t cols);
    void resize(size_t newRows, size_t newCols);
    void updateFormulas();
    int getRowCount() const { return rowCount; }
    int getColCount() const { return colCount; }
    std::string getCellFormula(size_t row, size_t col) const;
    void setCell(size_t row, size_t col, const std::string &value);
    std::string getCell(size_t row, size_t col) const;
    std::string columnToLabel(int col) const;
    void display() const;
    bool isValidCell(const std::string &reference) const;
    std::string evaluate(const std::string &formula);
};

} // namespace Spreadsheet

#endif // SPREADSHEET_H
