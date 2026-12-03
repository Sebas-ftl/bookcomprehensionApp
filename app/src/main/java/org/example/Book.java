package org.example;

import java.nio.file.Path;

public class Book {

    private final String title;
    private final String author;
    private final String bookCoverURL;
    private final Path bookFolder;

    public Book(String title, String author, String bookCoverURL, Path bookFolder){
      this.title = title;
      this.author = author;
      this.bookCoverURL = bookCoverURL;
      this.bookFolder = bookFolder;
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

    public Path getBookFolder() {
      return bookFolder;
    }
    }
