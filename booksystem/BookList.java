/*
 * @author Sattar, Farzana
 * @author Do, Anh
 * @author Dubicki, Damian
 * 
 * Application: Book Inventory System
 * Object Oriented Programming 2 - Java Final Project
 * Professor: Hosein Marzi
 * Course: PROG24178
 * Submission Date: March 31, 2023
 */

// Package declaration
package booksystem;

// Imports
import java.util.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.io.*;
import booksystem.Book.Genre;
import booksystem.Book.Subject;

// Import Scanner
import java.util.Scanner;

// Declare BookList class
public class BookList {
    // Define an ArrayList to hold a list of Book objects
    private ArrayList<Book> bookList = new ArrayList<>();

    // Initialize an empty book list
    public BookList() {
        this.bookList = new ArrayList<>();
    }

    // Initialize a book list with the passed Book objects
    public BookList(Book... book) throws Exception {
        for (int i = 0; i < book.length; i++) {
            bookList.add(book[i]);
        }
    }

    // Create a book list from a file path
    public BookList(String filename) {
        this(new File(filename));

    }

    // Create a book list from a file object
    public BookList(File file) {
        try {
            Scanner sc = new Scanner(file);
            this.bookList = new ArrayList<>();
            while (sc.hasNextLine()) {
                // Read each line of book data from the file
                String bookName = sc.nextLine();
                String bookAuthor = sc.nextLine();
                String publisher = sc.nextLine();
                Date datePublished = new SimpleDateFormat("yyyy-MM-dd")
                .parse(sc.nextLine());
                String editor = sc.nextLine();
                String awards = sc.nextLine();
                char coverType = (sc.nextLine()).charAt(0);
                Genre genre = Enum.valueOf(Genre.class,sc.nextLine()
                .toUpperCase());
                Subject subject = Enum.valueOf(Subject.class,
                sc.nextLine().toUpperCase());
                double rating = Double.parseDouble(sc.nextLine());
                int pageNum = Integer.parseInt(sc.nextLine());
                int isbn = Integer.parseInt(sc.nextLine());
                boolean isEbook = Boolean.parseBoolean(sc.nextLine());
                int readingLevel = Integer.parseInt(sc.nextLine());
                double price = Double.parseDouble(sc.nextLine());

                // Create a new Book object
                Book book = new Book(bookName, bookAuthor, publisher,
                        datePublished, editor, awards, coverType, genre,
                        subject, rating, pageNum, isbn, isEbook, readingLevel,
                        price);

                bookList.add(book);
            }
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get book object by index
    public Book get(int index) {
        if (index < 0 || index >= bookList.size()) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return bookList.get(index);
    }

    // Add a book object to the list
    public void add(Book book) {
        bookList.add(book);
    }

    // Insert a book object at a specific index
    public void insert(Book book, int index) {
        if (index < 0 || index >= bookList.size()) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        for (int i = 0; i < bookList.size(); i++) {
            if (index == i) {
                bookList.add(i, bookList.get(i));
                break;
            }
        }
    }

    // Remove a book object from the list
    public void remove(Book book) {
        bookList.remove(book);
    }

    // Set the value of a book object at a specific index
    public void set(Book book, int index) {
        if (index < 0 || index >= bookList.size()) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        for (int i = 0; i < bookList.size(); i++) {
            if (index == i) {
                bookList.set(i, book);
            }
        }
    }

    // Find the index of a book object
    public int indexOfBook(Book book) {
        int index = 0;
        for (int i = 0; i < bookList.size(); i++) {
            // if the book is found in the list, break the loop
            if (bookList.get(i).getIsbn() == book.getIsbn()) {
                break;
            } else {
                index++; // if the book is not found, increment the index
            }
        }
        return index; // return the index of the book
    }

    // Return the size of the bookList
    public int size() {
        return bookList.size();
    }

    // Clear the entire bookList
    public void clear() {
        for (int i = 0; i < bookList.size(); i++) {
            bookList.clear();
        }
    }

    // Search BookList by title and return list of books with given title
    public BookList findBookByTitle(String bookName) {
        // create a new BookList object titleList
        BookList titleList = new BookList();
        // Loop through existing BookList
        for (int i = 0; i < bookList.size(); i++) {
            // Convert bookName and the book object's bookName to lowercase to
            // allow them to be compared using the compareTo method
            if (bookList.get(i).getBookName().toLowerCase()
            .contains((bookName).toLowerCase())) {
                // Add to list if search and BookList data match
                titleList.add(bookList.get(i));
            }
        }
        return titleList; // return BookList with the given title
    }

    // Search BookList by ISBN and return list of books with given ISBN
    public Book findBookByISBN(int isbn) {
        Book isbnBook = new Book(); // create a new BookList object
        // Loop through existing BookList
        for (int i = 0; i < bookList.size(); i++) {
            if (isbn == bookList.get(i).getIsbn()) { // Search for correct ISBN
                isbnBook = bookList.get(i);
            }
        }
        return isbnBook; // return the book with the given ISBN
    }

    // Search BookList by author and return list of books with given author
    public BookList findBookByAuthor(String author) {
        BookList authorList = new BookList(); // create a new BookList object
        for (int i = 0; i < bookList.size(); i++) {
            // Convert author and the book object's author to lowercase to
            // allow them to be compared using the compareTo method
            if (bookList.get(i).getAuthor().toLowerCase()
                    .contains(author.toLowerCase())) {
                // Add to list if search and BookList data match
                authorList.add(bookList.get(i));
            }
        }
        return authorList; // return the BookList with the given author
    }

    // write value of the list to its binary file
    public void writeToFile(File file) {
        try {
            // create a new PrintWriter object to write to the data file
            PrintWriter writer = new PrintWriter
            ("booksystem/data.txt");
            for (int i = 0; i < bookList.size(); i++) {
                // using the writer object and print method, it will write out
                // the all datafields of each object
                writer.println(bookList.get(i).getBookName());
                writer.println(bookList.get(i).getAuthor());
                writer.println(bookList.get(i).getPublisher());
                writer.println(new SimpleDateFormat("yyyy-MM-dd")
                    .format(bookList.get(i).getDatePublished()));
                writer.println(bookList.get(i).getEditor());
                writer.println(bookList.get(i).getAwards());
                writer.println(bookList.get(i).getCoverType());
                writer.println(bookList.get(i).getGenre().toString());
                writer.println(bookList.get(i).getSubject().toString());
                writer.println(bookList.get(i).getRating());
                writer.println(bookList.get(i).getPageNumber());
                writer.println(bookList.get(i).getIsbn());
                writer.println(bookList.get(i).getIsEbook());
                writer.println(bookList.get(i).getReadingLevel());
                writer.println(bookList.get(i).getPrice());
            }
            // Close PrintWriter
            writer.close();
        } catch (FileNotFoundException e1) {
            e1.printStackTrace();
        }
    }

    // Writes to a file with the given filename
    public void writeToFile(String filename) {
        // Create a new File object with the filename
        File file = new File(filename);
        writeToFile(file);
    }

    // Return the bookList ArrayList
    public ArrayList<Book> getBooks() {
        return bookList;
    }
}