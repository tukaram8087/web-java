package com.omkar.boot.bookapp.service;

import java.util.List;

import com.omkar.boot.bookapp.dto.BookDTO;

public interface BookService {
	 public boolean createNewBook(BookDTO objBook);
	    public List<BookDTO> getAllBooks(int pageNo, int size);
	    public List<BookDTO> getBooksByGenre(String genre);
	    public boolean isBookAvailable(int id);
	    public BookDTO isBookAvailable(String name);
}
