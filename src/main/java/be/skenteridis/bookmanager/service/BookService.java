package be.skenteridis.bookmanager.service;

import be.skenteridis.bookmanager.dto.BookCreateDTO;
import be.skenteridis.bookmanager.dto.BookResponseDTO;
import be.skenteridis.bookmanager.exception.BookNotFoundException;
import be.skenteridis.bookmanager.mapper.BookMapper;
import be.skenteridis.bookmanager.model.Book;
import be.skenteridis.bookmanager.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;
    private final BookMapper mapper;
    public BookService(BookRepository repository) {
        this.repository = repository;
        mapper = new BookMapper();
    }

    public BookResponseDTO getBookById(Long id) throws BookNotFoundException {
        return repository.findById(id).map(mapper::convertBookToResponseDTO).orElseThrow(() -> new BookNotFoundException("Book not found!"));
    }

    public List<BookResponseDTO> getBooks() {
        return repository.findAll().stream().map(mapper::convertBookToResponseDTO).toList();
    }

    public BookResponseDTO addBook(BookCreateDTO dto) {
        return mapper.convertBookToResponseDTO(
                repository.save(
                        mapper.convertCreateDTOToBook(dto)
                )
        );
    }

    public BookResponseDTO updateBook(Long id, BookCreateDTO dto) throws BookNotFoundException {
        Book book = repository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found!"));
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        return mapper.convertBookToResponseDTO(repository.save(book));
    }

    public boolean deleteBook(Long id) throws BookNotFoundException {
        Book book = repository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found!"));
        repository.delete(book);
        return true;
    }
}
