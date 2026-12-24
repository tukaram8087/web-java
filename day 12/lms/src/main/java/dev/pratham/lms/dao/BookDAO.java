package dev.pratham.lms.dao;

import java.util.List;

import dev.pratham.lms.entity.Book;

public interface BookDAO {
	
	public boolean createNewBook(Book objBook);
	public List<Book> getAllBooks(int pageNo, int size);
	public List<Book> getBooksByGenre(String genre);
	public boolean isBookAvailable(int id);
	public Book isBookAvailable(String name);
	
}
