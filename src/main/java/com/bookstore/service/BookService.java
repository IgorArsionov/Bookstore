package com.bookstore.service;

import com.bookstore.model.entities.Book;
import java.util.List;

public interface BookService {
    Book save(Book book);

    List<Book> findAll();
}
