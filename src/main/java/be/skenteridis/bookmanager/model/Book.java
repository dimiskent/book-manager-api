package be.skenteridis.bookmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity @Table(name = "books")
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title must not be blank!")
    private String title;

    @NotBlank(message = "Author must not be blank!")
    private String author;

    @NotBlank(message = "ISBN must not be blank!")
    @Column(unique = true)
    @Size(min = 13, max = 13, message = "ISBN must be 13 digits long!")
    private String isbn;

    public Book() {}
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
