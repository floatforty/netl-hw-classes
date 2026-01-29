import mytypes.*;

public class Main {
    public static void main(String[] args) {
        Author lovecraft = new Author("H.P.",   "Lovecraft", 4);
        Author james     = new Author("E.L.",   "James",     3);
        Author spirit    = new Author("Lyrica", "Spirit",    1);


        Book cthulhu = new Book("The Call of Cthulhu", 1928, lovecraft, 80);
        Book fiftyShades = new Book("Fifty Shades of Grey", 2011, james, 514);
        Book fracture = new Book("Fracture", 2040, spirit, 40);


        System.out.println(cthulhu);
        System.out.println("This book is " + (
            cthulhu.isBig()
            ? "big."
            : "small."    
        ));
        System.out.println(
            "Its approx. price is "
            + cthulhu.estimatePrice()
            + " RUB."
        );
        System.out.println(
            "It" 
            + (cthulhu.matches("of") ? " has " : " does not have ")
            + "the word 'of' in it."
        );
        System.out.println(
            "It" 
            + (cthulhu.matches("i") ? " has " : " does not have ")
            + "the letter 'i' in it."
        );
        System.out.println();


        System.out.println(fiftyShades);        
        System.out.println("This book is " + (
            fiftyShades.isBig()
            ? "big."
            : "small."    
        ));
        System.out.println(
            "Its approx. price is "
            + fiftyShades.estimatePrice()
            + " RUB."
        );
        System.out.println(
            "It" 
            + (fiftyShades.matches("of") ? " has " : " does not have ")
            + "the word 'of' in it."
        );
        System.out.println(
            "It" 
            + (fiftyShades.matches("i") ? " has " : " does not have ")
            + "the letter 'i' in it."
        );
        System.out.println();


        System.out.println(fracture);
        System.out.println("This book is " + (
            fracture.isBig()
            ? "big."
            : "small."    
        ));
        System.out.println(
            "Its approx. price is "
            + fracture.estimatePrice()
            + " RUB."
        );
        System.out.println(
            "It" 
            + (fracture.matches("of") ? " has " : " does not have ")
            + "the word 'of' in it."
        );
        System.out.println(
            "It" 
            + (fracture.matches("i") ? " has " : " does not have ")
            + "the letter 'i' in it."
        );
    }
}
