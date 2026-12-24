package org.bits.boot.rest.bookapp.controllers;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BooksController {

    private static final List<Map<String, Object>> BOOKS = List.of(
        Map.of("id", 1, "name", "temporibus", "author", "Jane Doe", "price", 499.0),
        Map.of("id", 2, "name", "Spring in Action", "author", "Craig Walls", "price", 799.0)
    );

    @GetMapping("/books")
    public List<Map<String, Object>> getAllBooks() {
        return BOOKS;
    }

    @GetMapping("/book")
    public Map<String, Object> getBookByName(@RequestParam(value = "name", required = false) String name) {
        if (name == null || name.isBlank()) {
            return BOOKS.get(0);
        }
        return BOOKS.stream()
                .filter(b -> name.equalsIgnoreCase((String) b.get("name")))
                .findFirst()
                .orElse(Map.of("message", "Book not found: " + name));
    }
}
