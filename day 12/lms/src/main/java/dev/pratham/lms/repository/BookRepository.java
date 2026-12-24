package dev.pratham.lms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import dev.pratham.lms.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
	
	@Query("select objBook from Book objBook where objBook.bookGenre=:genre")
	public List<Book> getBooksByGenre(@Param("genre") String genre);
	public Book findByBookName(String bookName);
	
}
