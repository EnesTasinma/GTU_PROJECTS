# Compiler
JAVAC = javac
JAVA = java

# Source files
SOURCES = Main.java MyHeap.java MyPriorityQueue.java MyUser.java MyTask.java

# Class files
CLASSES = Main.class MyHeap.class MyPriorityQueue.class MyUser.class MyTask.class

# Default target
all: build

# Build target
build:
	$(JAVAC) $(SOURCES)

# Run target
run: build
	$(JAVA) Main $(ARGS)

# Clean target
clean:
	rm -f $(CLASSES)
