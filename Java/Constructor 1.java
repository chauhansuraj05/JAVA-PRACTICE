class Book {
    int id;
    String title;
    String author;

   
    Book() {
        id = 0;
        title = "Unknown";
        author = "Unknown";
    }

   
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("----------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        
        Book b1 = new Book();

      
        System.out.println("Default Book Details:");
        b1.display();

       
        b1.id = 101;
        b1.title = "Java Programming";
        b1.author = "James Gosling";

       
        System.out.println("Updated Book Details:");
        b1.display();
    }
}
