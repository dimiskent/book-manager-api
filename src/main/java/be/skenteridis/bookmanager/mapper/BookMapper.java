package be.skenteridis.bookmanager.mapper;

import be.skenteridis.bookmanager.dto.BookCreateDTO;
import be.skenteridis.bookmanager.dto.BookResponseDTO;
import be.skenteridis.bookmanager.model.Book;

public class BookMapper {
    public Book convertCreateDTOToBook(BookCreateDTO dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        return book;
    }
    public BookResponseDTO convertBookToResponseDTO(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        return dto;
    }
}
