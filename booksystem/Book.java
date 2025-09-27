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

//declare package
package booksystem;

import java.util.Date;

//declare class
public class Book{

    //private fifteen data fields
	private String bookName;
	private String author;
	private String publisher;
	private Date datePublished;
	private double rating;
	private String editor;
	private int pageNumber;
	private int isbn;
	private boolean isEbook;
	private int readingLevel;
	private String awards;
	private double price;
	private char coverType;
	private Genre genre;
    private Subject subject;
        
    //enum genre data fields
    public enum Genre {
        FICTION("Fiction"),
        NONFICTION("Nonfiction"),
        ROMANCE("Romance"), 
        FANTASY("Fantasy"),
        HISTORY("History"), 
        ACTION("Action"),
        HORROR("Horror"),
        THRILLER("Thriller"),
        YOUNGADULT("YoungAdult"),
        COMEDY("Comedy"),
        ADVENTURE("Adventure"); 

        //initialize specific values to the enum
        private String labelG; 

        //enum constructor
        Genre(String labelG){
            this.labelG = labelG; 
        }
        //return the string representation of the enum
        public String toString(){
            return labelG; 
        }
    }

    //enum subject data fields
    public enum Subject {
        FRIENDSHIP("Friendship"), 
        FAMILY("Family"), 
        DEATH("Death"),
        LOVE("Love"), 
        REDEMPTION("Redemption"),
        REVENGE("Revenge"), 
        POWER("Power"), 
        OPPRESSION("Oppression"), 
        SACRIFICE("Sacrifice"), 
        FREEDOM("Freedom"), 
        PREJUDICE("Prejudice"), 
        BETRAYAL("Betrayal"); 
           
        //initialize specific values to the enum
        private String labelS; 
            
        //enum constructor
        Subject(String labelS){
            this.labelS = labelS; 
        }

        //return the string representation of the enum
        public String toString(){                    
            return labelS; 
        }
    }
    
    //default constructor
    public Book(){
    }

    //argument constructor (takes in all fifteen data fields as parameters)
    public Book(String bookName, String author, String publisher, 
        Date datePublished, String editor, String awards, 
        char coverType, Genre genre, Subject subject, double rating, 
        int pageNumber, int isbn, boolean isEbook, int readingLevel, 
        double price
    ){
        setBookName(bookName);
        setAuthor(author);
        setPublisher(publisher);
        setDatePublished(datePublished);
        setRating(rating);
        setEditor(editor);
        setPageNumber(pageNumber);
        setIsbn(isbn);
        setIsEbook(isEbook);
        setReadingLevel(readingLevel);
        setAwards(awards);
        setPrice(price);
        setCoverType(coverType);
        setGenre(genre);
        setSubject(subject);
    }
    
    //method used to retrieve the book's name
    public String getBookName() {
	return this.bookName;
    }

    //method used to set the book's name
    public void setBookName(String bookName) {
	this.bookName = bookName;
    }
    //method used to retrieve the author's name
    public String getAuthor() {
	return this.author;
    }

    //method used to set the author's name
    public void setAuthor(String author) {
            this.author = author;   
    }
    //method used to retrieve the publisher's name
    public String getPublisher() {
	return this.publisher;
    }

    //method used to set the publisher's name
    public void setPublisher(String publisher) {
	this.publisher = publisher;
    }

    //method used to retrieve the date published
    public Date getDatePublished() {
	return this.datePublished;
    }

    //method used to set the date published
    public void setDatePublished(Date datePublished) {
	this.datePublished = datePublished;
    }

    //method used to get a book's rating
    public double getRating() {
	return this.rating;
    }

    //method used to set a book's rating
    public void setRating(double rating) {
	this.rating = rating;
    }

    //method used to get a book's editor
    public String getEditor() {
	return this.editor;
    }

    //method used to set a book's editor
    public void setEditor(String editor) {
	this.editor = editor;
    }
    
    //method used to get number of pages in a book
    public int getPageNumber() {
	return this.pageNumber;
    }

    //method used to set the number of pages in a book
    public void setPageNumber(int pageNumber) {
	this.pageNumber = pageNumber;
    }

    //method used to get a book's isbn
    public int getIsbn() {
	return this.isbn;
    }

	//method used to set a book's isbn
    public void setIsbn(int isbn) {
	this.isbn = isbn;
    }

    //method to check if a book is available in e-book
    public boolean getIsEbook() {
	return this.isEbook;
    }

	//method used to set if a book is available in e-book
    public void setIsEbook(boolean isEbook) {
    	this.isEbook = isEbook;
    }

    //method used to get reading level/grade
    public int getReadingLevel() {
	return this.readingLevel;
    }

    //method used to set reading level/grade
    public void setReadingLevel(int readingLevel) {
	this.readingLevel = readingLevel;
    }

    //method used to get a book's award
    public String getAwards() {
	return this.awards;
    }

    //method used to set a book's award
    public void setAwards(String awards) {
	this.awards = awards;
    }

    //method used to get a book's price
    public double getPrice() {		
        return this.price;
    }

    //method used to set a book's price
    public void setPrice(double price) {
        this.price = price;
    }

    //method used to get cover type
    public char getCoverType() {
        return this.coverType;
    }

	//method used to set cover type
    public void setCoverType(char coverType) {
        this.coverType = coverType;
    }

    //method used to get genre
    public Genre getGenre() {
        return this.genre;
    }
    
    //method used to set genre 
    public void setGenre(Genre genre) {
        this.genre = genre;
    }
        
    //method used to get subject
    public Subject getSubject(){
        return this.subject;
    }
        
    //method used to set subject
    public void setSubject(Subject subject){
        this.subject = subject;
    }
        
    //toString method overrided to provide different implementation 
    public String toString(){
        return "\nBook Name: " + getBookName() + "\nAuthor: " + getAuthor() + 
            "\nPublisher: " + getPublisher() + "\nPublisher Date: " + 
            getDatePublished() + "\nRating: " + getRating() + "\nEditor: " + 
            getEditor() + "\nPage Number: " + getPageNumber() + "\nISBN: " + 
            getIsbn() + "\nE-Book: " + getIsEbook() + "\nReading Level: " + 
            getReadingLevel() + "\nAwards: " + getAwards() + "\nPrice: " + 
            getPrice() + "\nCover Type: " + getCoverType() + "\nGenre: " + 
            getGenre() + "\nSubject: " + getSubject();
    }
}