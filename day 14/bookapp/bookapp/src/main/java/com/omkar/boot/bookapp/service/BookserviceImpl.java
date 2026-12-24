package com.omkar.boot.bookapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.omkar.boot.bookapp.dao.BookDAO;
import com.omkar.boot.bookapp.dto.BookDTO;
import com.omkar.boot.bookapp.entity.Book;
import com.omkar.boot.bookapp.exception.BookException;
@Service
public class BookserviceImpl implements BookService {

    @Autowired
    BookDAO bookDAO;

    @Override
    public boolean createNewBook(BookDTO objBook) {
        Book entity = new Book();
        BeanUtils.copyProperties(objBook, entity);
        return bookDAO.createNewBook(entity);
    }

    @Override
    public List<BookDTO> getAllBooks(int pageNo, int size) {
        List<Book> dbList = bookDAO.getAllBooks(pageNo, size);
        ArrayList<BookDTO> dtoList = new ArrayList<>();
        for (Book entity : dbList) {
            BookDTO dto = new BookDTO();
            BeanUtils.copyProperties(entity, dto);
            dtoList.add(dto);
        }
        return dtoList;
    }

    @Override
    public List<BookDTO> getBooksByGenre(String genre) {
        List<Book> dbList = bookDAO.getBooksByGenre(genre);
        ArrayList<BookDTO> dtoList = new ArrayList<>();
        for (Book entity : dbList) {
            BookDTO dto = new BookDTO();
            BeanUtils.copyProperties(entity, dto);
            dtoList.add(dto);
        }
        return dtoList;
    }

    @Override
    public boolean isBookAvailable(int id) {
        return bookDAO.isBookAvailable(id);
    }

    @Override
    public BookDTO isBookAvailable(String name) {
        Book entity = bookDAO.isBookAvailable(name);
        if (entity == null) {
            throw new BookException("No such book");
        }
        BookDTO dto = new BookDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
