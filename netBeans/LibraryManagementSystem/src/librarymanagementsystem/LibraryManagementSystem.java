package librarymanagementsystem;

import java.util.ArrayList;

// Base class
class Book {
    String title;
    String author;
    
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
    
    public void displayInfo() {
        System.out.println("Title: " + title + ", Author: " + author);
    }
}

// Derived class demonstrating inheritance
class EBook extends Book {
    double fileSizeMB;
    
    public EBook(String title, String author, double fileSizeMB) {
        super(title, author);
        this.fileSizeMB = fileSizeMB;
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("File Size: " + fileSizeMB + " MB");
    }
}

public class LibraryManagementSystem {  // ← CHANGED THIS
    public static void main(String[] args) {
        // Polymorphism: using Book reference for EBook object
        Book physicalBook = new Book("Clean Code", "Robert C. Martin");
        Book digitalBook = new EBook("Java Basics", "John Doe", 2.5);
        
        // Store books in a collection
        ArrayList<Book> library = new ArrayList<>();
        library.add(physicalBook);
        library.add(digitalBook);
        
        // Display all books
        System.out.println("Library Catalog:");
        for (Book b : library) {
            b.displayInfo(); // Demonstrates polymorphism
            System.out.println("---------------");
        }
    }
}