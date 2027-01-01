
package Library_System;

public class Book {
    
    //attributes
    private String isbn;
    private String title;
    private String author;
    private int publishYear;
    
    //constructors
    public Book(){
        
    }
    
    public Book(String isbn, String title, String author, int publishYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
    }

    //getters and setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    //toString to return book information
    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        b.append("Book Information\n");
        b.append("ISBN= " + isbn + "\n");
        b.append("Title= " + title + "\n");
        b.append("Author= " + author + "\n");
        b.append("Publish Year= " + publishYear + "\n");
        
        return b.toString();
    }
    
    
    
}
