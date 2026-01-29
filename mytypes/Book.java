package mytypes;

public class Book {
    public static final int PAGE_COST = 3;
    public String title;
    public int releaseYear;
    public Author author;
    public int pages;

    public Book(String title, int releaseYear, Author author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }

    public String toString() {
        return this.title + " (" + this.releaseYear + ") by " + this.author;
    }

    public boolean isBig() {
        return this.pages > 500;
    }

    public boolean matches(String word) {
        return this.title.contains(word)
        || this.author.firstName.contains(word)
        || this.author.lastName.contains(word);
    }

    public int estimatePrice() {
        int priceEstimate = (int) Math.floor(
            this.pages * PAGE_COST * Math.sqrt(this.author.rating)
        );
        return Math.max(priceEstimate, 250);
    }

}