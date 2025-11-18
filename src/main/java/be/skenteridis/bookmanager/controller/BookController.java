package be.skenteridis.bookmanager.controller;

import be.skenteridis.bookmanager.dto.BookCreateDTO;
import be.skenteridis.bookmanager.dto.BookResponseDTO;
import be.skenteridis.bookmanager.exception.BookNotFoundException;
import be.skenteridis.bookmanager.service.BookService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@Validated
public class BookController {
    private final BookService service;
    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> getBooks() {
        List<BookResponseDTO> books = service.getBooks();
        return books.isEmpty() ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@Positive @PathVariable Long id) throws BookNotFoundException {
        return ResponseEntity.ok(service.getBookById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@Positive @PathVariable Long id, @Valid @RequestBody BookCreateDTO dto) throws BookNotFoundException {
        return ResponseEntity.ok(service.updateBook(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@Positive @PathVariable Long id) throws BookNotFoundException {
        return ResponseEntity.ok(service.deleteBook(id));
    }

    @PostMapping
    public ResponseEntity<?> addBook(@Valid @RequestBody BookCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addBook(dto));
    }
}
