JAVAC=javac
JAVA=java
JAR=jar
ENCODING=-encoding UTF-8
SRC_DIR=src
TEST_DIR=test
BIN_DIR=classes
JAR_NAME=coo-projet.jar
MAIN_CLASS=main.Main
LIB_DIR=lib
JUNIT=$(LIB_DIR)/junit-console.jar

SOURCES=$(shell find $(SRC_DIR) -name "*.java")
TESTS=$(shell find $(TEST_DIR) -name "*.java")

all: compile

compile:
	mkdir -p $(BIN_DIR)
	$(JAVAC) $(ENCODING) -d $(BIN_DIR) $(SOURCES)

test: compile
	$(JAVAC) $(ENCODING) -cp "$(BIN_DIR):$(JUNIT)" -d $(BIN_DIR) $(TESTS)
	$(JAVA) -jar $(JUNIT) --class-path $(BIN_DIR) --scan-class-path

clean:
	rm -rf $(BIN_DIR)

jar: compile
	$(JAR) --create --file $(JAR_NAME) --main-class $(MAIN_CLASS) -C $(BIN_DIR) .

run: jar
	$(JAVA) -jar $(JAR_NAME)

.PHONY: all compile test clean jar run
