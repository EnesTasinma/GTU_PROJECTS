SRC = src
BUILD = build
DOC = doc
ARGS=data/input.txt data/

collect:
	find $(SRC) -name "*.java" > sources.txt

build: collect
	javac -d $(BUILD) @sources.txt

run:
	java -cp $(BUILD) Main.Main $(ARGS)

test:
	java -cp $(BUILD) Tests.UnitTest


doc:
	javadoc -d $(DOC) @sources.txt

clean:
	rm -rf $(BUILD) sources.txt $(DOC)
