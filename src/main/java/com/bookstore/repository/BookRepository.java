package com.bookstore.repository;

import com.bookstore.model.entities.Book;
import java.util.List;

public interface BookRepository {
    Book save(Book book);

    List<Book> findAll();
}
