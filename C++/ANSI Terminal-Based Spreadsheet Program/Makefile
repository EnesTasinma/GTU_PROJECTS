# Compiler
CXX = g++

# Compiler flags
CXXFLAGS = -std=c++17 -Wall -Wextra -O2

# Executable name
TARGET = spreadsheet_app

# Source files
SRC = AnsiTerminal.cpp \
      Cell.cpp \
      CSVHandler.cpp \
      Spreadsheet.cpp \
      SpreadsheetNavigator.cpp \
      main.cpp

# Header files (for dependency generation)
HEADERS = AnsiTerminal.h \
          Cell.h \
          CSVHandler.h \
          Spreadsheet.h \
          SpreadsheetNavigator.h

# Object files
OBJ = $(SRC:.cpp=.o)

# Default target
all: $(TARGET)

# Build the executable
$(TARGET): $(OBJ)
	$(CXX) $(CXXFLAGS) -o $@ $^

# Compile source files into object files
%.o: %.cpp $(HEADERS)
	$(CXX) $(CXXFLAGS) -c $< -o $@

# Clean build artifacts
clean:
	rm -f $(OBJ) $(TARGET)

# Run the application
run: $(TARGET)
	./$(TARGET)

# Phony targets
.PHONY: all clean run
