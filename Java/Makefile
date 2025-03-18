SRC_DIR = Data222_HW1
BUILD_DIR = build
MAIN_CLASS = Data222_HW1.System.Main
CONFIG_FILE = config.txt

collect:
	find $(SRC_DIR) -name "*.java" > sources.txt

build:
	mkdir -p $(BUILD_DIR)
	javac -d $(BUILD_DIR) @sources.txt

run: build
	# Copy config.txt to the build directory
	cp $(SRC_DIR)/$(CONFIG_FILE) $(BUILD_DIR)/
	# Run Java from the build directory
	cd $(BUILD_DIR) && java -cp . $(MAIN_CLASS)

clean:
	rm -rf $(BUILD_DIR) sources.txt
