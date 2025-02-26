#ifndef CELL_H
#define CELL_H

#include <string>

class Cell {
private:
    std::string value;    
    std::string formula;  
    bool isFormula;       

public:
    Cell();
    const std::string& getValue() const;
    void setValue(const std::string& newValue);
    const std::string& getFormula() const;
    void setFormula(const std::string& newFormula);
    bool isFormulaCell() const;
};


#endif // CELL_H
