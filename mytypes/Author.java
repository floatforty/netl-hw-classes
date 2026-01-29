package mytypes;

public class Author {
    public String firstName;
    public String lastName;
    public int rating;
    
    public Author(String firstName, String lastName, int rating) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.rating = rating;
    }

    public String toString() {
        return this.firstName + " " + this.lastName + " (" + this.rating + "*)";
    } 
}
