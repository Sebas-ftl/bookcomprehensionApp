// Unused: May implement in third sprint to make books easier to access and use

package org.example;

public class Book {

    private final String title;
    private final String author;
    private final String bookCoverURL;

    public Book(String title, String author, String bookCoverURL){
      this.title = title;
      this.author = author;
      this.bookCoverURL = bookCoverURL;
    }
    
    public String getTitle() {
      return title;
    } 
    
    public String getAuthor() {
      return author;
    }
    
    public String getCoverURL() {
      return bookCoverURL;
    }

    }
