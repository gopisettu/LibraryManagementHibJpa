package com.library.dao;

import com.library.enums.Genre;
import com.library.enums.Status;
import com.library.model.Book;
import com.library.model.Member;

import java.util.List;

public interface BookDao {
    Book saveBook(Book book);

    Book findBookById(int id);


    List<Book> findAllBooks();

    Book updateBook(Book book);

    void deleteBook(Book book);

    List<Book> findBookByAuthor(int authorId);

    List<Book> findBorrowedBooks(int memberId);

    List<Book> filterBooks(Genre genre, Status status, int year, int authorId, String title);
}
