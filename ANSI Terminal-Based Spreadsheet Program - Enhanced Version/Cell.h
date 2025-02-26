#ifndef CELL_H
#define CELL_H

#include <string>
#include <stdexcept>

namespace CellNS{

/**
 * @brief Abstract Base Class for a cell in the spreadsheet.
 * 
 * This class defines the interface for all cell types. It provides pure virtual
 * functions that must be implemented by derived classes.
 */
class Cell {
public:
    /**
     * @brief Virtual destructor for proper cleanup of derived classes.
     */
    virtual ~Cell() = default;

    /**
     * @brief Gets the value of the cell as a string.
     * 
     * @return The value of the cell.
     */
    virtual const std::string getValue() const = 0;

    // Pure virtual function to set the value of the cell
    virtual void setValue(const std::string& newValue) = 0;
};

/**
 * @brief Class representing a cell that stores a formula.
 * 
 * The FormulaCell class stores a formula in the form of a string and also
 * caches the evaluated result of the formula.
 */
class FormulaCell : public Cell {
private:
    std::string formula;      ///< The raw formula as a string.
    std::string cachedValue;  ///< The evaluated result of the formula

public:
    /**
     * @brief Constructor to initialize a formula cell with an optional formula.
     * 
     * @param initialFormula The initial formula to set in the cell.
     */
    FormulaCell(const std::string& initialFormula = "")
        : formula(initialFormula), cachedValue("0") {}

    /**
     * @brief Gets the raw formula as a string.
     * 
     * @return The raw formula in the cell.
     */
    const std::string& getFormula() const { return formula; }

    /**
     * @brief Gets the cached value of the evaluated formula.
     * 
     * @return The evaluated result as a string.
     */
    const std::string getValue() const override { return cachedValue; }

    /**
     * @brief Sets a new value in the cell.
     * 
     * @param newValue The new value to set in the cell.
     */
    void setValue(const std::string& newFormula) override {
        if (newFormula[0] != '=') {
            throw std::runtime_error("Formula must start with '='");
        }
        formula = newFormula;
    }

    /**
     * @brief Sets the cached value of the evaluated formula.
     * 
     * @param newValue The new cached value to set.
     */
    void setCachedValue(const std::string& newValue) { cachedValue = newValue; }
};



/**
 * @brief Base class for cells that store values (integers, strings, or doubles).
 * 
 * The ValueCell class provides common functionality for cells that store different
 * types of values.
 */
class ValueCell : public Cell {
protected:
    std::string value; ///< The value of the cell as a string.
public:
    /**
     * @brief Constructor to initialize a value cell with an optional initial value.
     * 
     * @param initialValue The initial value to set in the cell.
     */
    explicit ValueCell(const std::string& initialValue = "");

    /**
     * @brief Gets the value of the cell.
     * 
     * @return The value of the cell as a string.
     */
    const std::string getValue() const override;

    /**
     * @brief Sets a new value in the cell.
     * 
     * @param newValue The new value to set in the cell.
     */
    void setValue(const std::string& newValue) override;
};

/**
 * @brief Class representing a cell that stores an integer value.
 * 
 * The IntValueCell class ensures that only valid integer values are stored in the cell.
 */
class IntValueCell : public ValueCell {
public:
    /**
     * @brief Constructor to initialize an integer value cell with an optional initial value.
     * 
     * @param initialValue The initial value to set in the cell.
     */
    explicit IntValueCell(const std::string& initialValue = "");

    /**
     * @brief Sets a new integer value in the cell.
     * 
     * The value must be a valid integer.
     * 
     * @param newValue The new integer value to set in the cell.
     * @throws std::invalid_argument If the value is not a valid integer.
     */
    void setValue(const std::string& newValue) override;
};

/**
 * @brief Class representing a cell that stores a string value.
 * 
 * The StringValueCell class is used to store textual data in the cell.
 */
class StringValueCell : public ValueCell {
public:
    /**
     * @brief Constructor to initialize a string value cell with an optional initial value.
     * 
     * @param initialValue The initial value to set in the cell.
     */
    explicit StringValueCell(const std::string& initialValue = "");
};

/**
 * @brief Class representing a cell that stores a double (floating-point) value.
 * 
 * The DoubleValueCell class ensures that only valid double values are stored in the cell.
 */
class DoubleValueCell : public ValueCell {
public:
    /**
     * @brief Constructor to initialize a double value cell with an optional initial value.
     * 
     * @param initialValue The initial value to set in the cell.
     */
    explicit DoubleValueCell(const std::string& initialValue = "");

    /**
     * @brief Sets a new double value in the cell.
     * 
     * The value must be a valid floating-point number.
     * 
     * @param newValue The new double value to set in the cell.
     * @throws std::invalid_argument If the value is not a valid double.
     */
    void setValue(const std::string& newValue) override;
};

} // namespace CellNS

#endif // CELL_H





