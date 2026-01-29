.PHONY: build run clean

Author.class:
	javac mytypes/Author.java

Book.class: Author.class
	javac mytypes/Book.java

Main.class: Book.class
	javac Main.java

all: Main.class

run: all
	java Main

clean:
	rm -f Main.class mytypes/Author.class mytypes/Book.class
