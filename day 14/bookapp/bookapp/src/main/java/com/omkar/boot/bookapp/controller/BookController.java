package com.omkar.boot.bookapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.omkar.boot.bookapp.dto.BookDTO;
import com.omkar.boot.bookapp.entity.Book;
import com.omkar.boot.bookapp.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<String> createBook(@RequestBody BookDTO bookDTO) {
        boolean created = bookService.createNewBook(bookDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(created ? "Book created" : "Book not created");
    }

    @GetMapping
    public List<BookDTO> getAllBooks(
            @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "10") int size) {
        return bookService.getAllBooks(pageNo, size);
    }

    @GetMapping("/genre/{genre}")
    public List<BookDTO> getBooksByGenre(@PathVariable String genre) {
        return bookService.getBooksByGenre(genre);
    }

    @GetMapping("/available/id/{id}")
    public boolean isBookAvailableById(@PathVariable int id) {
        return bookService.isBookAvailable(id);
    }

    @GetMapping("/available/name")
    public BookDTO isBookAvailableByName(@RequestParam String name) {
        return bookService.isBookAvailable(name);
    }
}
