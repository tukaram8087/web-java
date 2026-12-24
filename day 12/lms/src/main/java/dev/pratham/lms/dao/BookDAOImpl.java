package dev.pratham.lms.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import dev.pratham.lms.entity.Book;
import dev.pratham.lms.exceptions.BookException;
import dev.pratham.lms.repository.BookRepository;

@Repository
public class BookDAOImpl implements BookDAO {

	@Autowired
	BookRepository bookRepository;

	@Override
	public boolean createNewBook(Book objBook) {
		if (bookRepository.findByBookName(objBook.getBookName()) != null)
			throw new BookException("Book already exist");

		bookRepository.save(objBook);
		return true;
	}

	@Override
	public List<Book> getAllBooks(int pageNo, int size) {
		Pageable page = PageRequest.of(pageNo, size);
	
		return bookRepository.findAll(page).toList();
	}

	@Override
	public List<Book> getBooksByGenre(String genre) {
		return bookRepository.getBooksByGenre(genre);
	}

	@Override
	public boolean isBookAvailable(int id) {
		return bookRepository.existsById(id);
	}

	@Override
	public Book isBookAvailable(String name) {
		return bookRepository.findByBookName(name);
	}

}
