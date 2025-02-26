#include "Cell.h"

// Constructor
Cell::Cell() : value(""), formula(""), isFormula(false) {}

// Getter for value
const std::string& Cell::getValue() const {
    return value;
}

// Setter for value
void Cell::setValue(const std::string& newValue) {
    value = newValue;
}

// Getter for formula
const std::string& Cell::getFormula() const {
    return formula;
}

// Setter for formula
void Cell::setFormula(const std::string& newFormula) {
    formula = newFormula;
    isFormula = true; // Mark this cell as a formula cell
}

// Check if the cell contains a formula
bool Cell::isFormulaCell() const {
    return isFormula;
}
