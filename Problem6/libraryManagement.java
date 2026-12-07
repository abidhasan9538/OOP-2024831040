import java.util.ArrayList;

class Books {
    int bookId;
    String bookName;
    String bookAuthor;
    String yearOfPub;
    float price;
    String status;   // "Available", "Issued", "Sold"

    static ArrayList<Books> allBooks = new ArrayList<>();

    Books(int bookId, String bookName, String bookAuthor, String yearOfPub, float price){
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = "Available";
    }

    void addNewBooks(){
        allBooks.add(this);
        System.out.println("Book added: " + bookName);
    }

    void deleteBooks(){
        allBooks.remove(this);
        System.out.println("Book deleted: " + bookName);
    }

    void displayBookDetails(){
        System.out.println("[" + bookId + "] " + bookName + " by " + bookAuthor + " (" + yearOfPub + ") - $" + price + " - " + status);
    }

    void inquiryBook(){
        System.out.println("Inquiry: '" + bookName + "' is " + status);
    }
}

class Publisher {
    int id;
    String name;
    String address;
    int phoneNo;

    static ArrayList<Publisher> allPublishers = new ArrayList<>();

    Publisher(int id, String name, String address, int phoneNo){
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    void addPub(){
        allPublishers.add(this);
        System.out.println("Publisher added: " + name);
    }

    void modifyPub(String newAddress, int newPhoneNo){
        this.address = newAddress;
        this.phoneNo = newPhoneNo;
        System.out.println("Publisher modified: " + name + ", " + address + ", " + phoneNo);
    }

    void deletePub(){
        allPublishers.remove(this);
        System.out.println("Publisher deleted: " + name);
    }

    void orderStatus(String bookName){
        System.out.println("Order for '" + bookName + "' from " + name + " is being processed.");
    }
}

class User {
    int userId;
    String userName;
    String userAddress;
    int phoneNo;

    static ArrayList<User> allUsers = new ArrayList<>();

    User(int userId, String userName, String userAddress, int phoneNo){
        this.userId = userId;
        this.userName = userName;
        this.userAddress = userAddress;
        this.phoneNo = phoneNo;
    }

    void addNewUser(){
        allUsers.add(this);
        System.out.println("User added: " + userName);
    }

    void deleteUser(){
        allUsers.remove(this);
        System.out.println("User deleted: " + userName);
    }

    void updateDetails(String newAddress, int newPhoneNo){
        this.userAddress = newAddress;
        this.phoneNo = newPhoneNo;
        System.out.println("User updated: " + userName + ", " + userAddress + ", " + phoneNo);
    }

    void returnBooks(Books b){
        b.status = "Available";
        System.out.println(userName + " returned '" + b.bookName + "'");
    }

    // fine is 5 per day late
    int payFine(int daysLate){
        int fine = daysLate * 5;
        System.out.println(userName + " paid fine: " + fine);
        return fine;
    }

    void bookPurchase(Books b){
        if(b.status.equals("Available")){
            b.status = "Sold";
            System.out.println(userName + " purchased '" + b.bookName + "' for $" + b.price);
        } else {
            System.out.println("'" + b.bookName + "' is not available for purchase.");
        }
    }
}

class Librarian {
    int id;
    String name;

    Librarian(int id, String name){
        this.id = id;
        this.name = name;
    }

    Books searchBook(String bookName){
        for(Books b : Books.allBooks){
            if(b.bookName.equalsIgnoreCase(bookName)){
                System.out.println("Found:");
                b.displayBookDetails();
                return b;
            }
        }
        System.out.println("Book '" + bookName + "' not found.");
        return null;
    }

    boolean verifyMember(int id){
        for(User u : User.allUsers){
            if(u.userId == id) return true;
        }
        return false;
    }

    void orderBooks(Publisher p, String bookName){
        System.out.println(name + " ordered '" + bookName + "' from " + p.name);
        p.orderStatus(bookName);
    }

    void sellBooks(User u, Books b){
        if(verifyMember(u.userId)){
            u.bookPurchase(b);
        } else {
            System.out.println(u.userName + " is not a member. Cannot sell.");
        }
    }
}

public class libraryManagement {
    public static void main(String[] args){
        Books b1 = new Books(1, "Java Basics", "Herbert Schildt", "2018", 25.5f);
        Books b2 = new Books(2, "Data Structures", "Mark Allen Weiss", "2014", 40f);
        b1.addNewBooks();
        b2.addNewBooks();

        Publisher p = new Publisher(1, "Oxford Press", "Dhaka", 17000000);
        p.addPub();
        p.modifyPub("Sylhet", 18000000);

        User u1 = new User(101, "Abid", "Sylhet", 19000000);
        User u2 = new User(102, "Karim", "Dhaka", 15000000);
        u1.addNewUser();

        Librarian lib = new Librarian(1, "Mr. Rahman");

        System.out.println();
        Books found = lib.searchBook("java basics");
        lib.searchBook("Physics");
        System.out.println("Is 101 a member? " + lib.verifyMember(101));
        System.out.println("Is 102 a member? " + lib.verifyMember(102));

        System.out.println();
        lib.sellBooks(u1, found);
        lib.sellBooks(u2, b2);
        b1.inquiryBook();
        lib.orderBooks(p, "Algorithms");

        System.out.println();
        u1.updateDetails("Chattogram", 11111111);
        u1.payFine(3);
        b2.status = "Issued";
        u1.returnBooks(b2);

        System.out.println("\nAll books:");
        for(Books b : Books.allBooks) b.displayBookDetails();

        b2.deleteBooks();
        u1.deleteUser();
        p.deletePub();
    }
}
