#include "Cell.h"
#include <stdexcept>

namespace CellNS{

// ValueCell Implementations
ValueCell::ValueCell(const std::string& initialValue)
    : value(initialValue) {}

const std::string ValueCell::getValue() const {
    return value;
}

void ValueCell::setValue(const std::string& newValue) {
    value = newValue;
}

// IntValueCell Implementations

IntValueCell::IntValueCell(const std::string& initialValue)
    : ValueCell(initialValue) {}

void IntValueCell::setValue(const std::string& newValue) {
    try {
        std::stoi(newValue); // Validate as integer
        value = newValue;
    } catch (...) {
        throw std::invalid_argument("Invalid integer value: " + newValue);
    }
}

// StringValueCell Implementations

StringValueCell::StringValueCell(const std::string& initialValue)
    : ValueCell(initialValue) {}

// No additional validation needed for StringValueCell

// DoubleValueCell Implementations

DoubleValueCell::DoubleValueCell(const std::string& initialValue)
    : ValueCell(initialValue) {}

void DoubleValueCell::setValue(const std::string& newValue) {
    try {
        std::stod(newValue); // Validate as double
        value = newValue;
    } catch (...) {
        throw std::invalid_argument("Invalid double value: " + newValue);
    }
}

}