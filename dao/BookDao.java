package com.library.dao;

import com.library.model.Book;
import com.library.model.Member;

import java.util.List;

public interface BookDao {
    Book saveBook(Book book);

    Book findBookById(int id);


    List<Book> findAllBooks();

    Book updateBook(Book book);

    void deleteBook(Book book);
}
