package com.library.dao;

import com.library.model.Author;

import java.util.List;

public interface AuthorDao {
    Author saveAuthor(Author author);

    Author findAuthorById(int id);

    List<Author> findAllAuthor();

    void deleteAuthor(Author author);

    Author updateAuthor(Author author);
}
