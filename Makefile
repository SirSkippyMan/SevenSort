# Makefile
# Compiles the setup file
# @author: Josh Nygaard
# v1.0

# Important references
CC = gcc
CFLAGS = -o sevenSort
SRC = setup.c
EXEC = sevenSort
OTHERS = *.class report.txt

all: $(SRC)
	@echo "Compiling setup file..."
	@$(CC) $(SRC) $(CFLAGS)
	@if [ $$? -eq 0 ]; then \
		echo "Success."; \
	else \
		echo "ERROR: Compilation failed. Please try again."; \
	fi

clean:
	@echo "Resetting program..."
	@rm -f $(EXEC) $(OTHERS)
	@if [ $$? -eq 0 ]; then \
		echo "Success."; \
	else \
		echo "ERROR: Cleanup failed. Please try again."; \
	fi