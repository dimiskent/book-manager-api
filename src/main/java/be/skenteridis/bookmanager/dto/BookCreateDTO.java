package be.skenteridis.bookmanager.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

public class BookCreateDTO {
    @NotBlank(message = "Title must not be blank!")
    private String title;

    @NotBlank(message = "Author must not be blank!")
    private String author;

    @NotBlank(message = "ISBN must not be blank!")
    @Column(unique = true)
    @Size(min = 13, max = 13, message = "ISBN must be 13 digits long!")
    private String isbn;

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
