package dev.pratham.lms.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.pratham.lms.dto.BookDTO;
import dev.pratham.lms.services.BookService;

@RestController
public class BookController {

	@Autowired
    private BookService bookService;

    @PostMapping("/newBook")
    public boolean createBook(@RequestBody BookDTO dto) {
        return bookService.createNewBook(dto);
    }

    @GetMapping("/allBooks/{pageNo}/{size}")
    public List<BookDTO> allBooks(@PathVariable("pageNo") int pageNo, @PathVariable("size") int size) {
    	System.out.println("controller called");
        return bookService.getAllBooks(pageNo, size);
    }

    @GetMapping("/bookByGenre")
    public List<BookDTO> byGenre(@RequestParam("genre") String genre) {
    	
        return bookService.getBooksByGenre(genre);
    }

    @GetMapping("/book")
    public BookDTO getBook(@RequestParam("name") String name) {
        return bookService.isBookAvailable(name);
    }
}
