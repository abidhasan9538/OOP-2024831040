class Book {
    String title;
    String author;

    // Constructor with only title -> author is not set (stays null)
    Book(String title){
        this.title = title;
    }

    // Constructor with title and author
    Book(String title, String author){
        this.title = title;
        this.author = author;
    }

    void display(){
        if(author == null){
            System.out.println("Title: " + title + ", Author: (not given)");
        } else {
            System.out.println("Title: " + title + ", Author: " + author);
        }
    }
}

public class libraryDemo {
    public static void main(String[] args){
        Book b1 = new Book("Java: The Complete Reference");
        Book b2 = new Book("Clean Code", "Robert C. Martin");

        b1.display();
        b2.display();
    }
}
