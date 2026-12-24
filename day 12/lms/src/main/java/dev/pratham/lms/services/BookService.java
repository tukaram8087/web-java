package dev.pratham.lms.services;

import java.util.List;

import dev.pratham.lms.dto.BookDTO;

public interface BookService {
	boolean createNewBook(BookDTO objBook);
    List<BookDTO> getAllBooks(int pageNo, int size);
    List<BookDTO> getBooksByGenre(String genre);
    boolean isBookAvailable(int id);
    BookDTO isBookAvailable(String name);
}
