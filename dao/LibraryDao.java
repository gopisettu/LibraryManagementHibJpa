package com.library.dao;

import com.library.model.Author;
import com.library.model.Book;
import com.library.model.Member;

public interface LibraryDao {

    Book saveBook(Book book);

    Member saveMember(Member member);

    Author saveAuthor(Author author);
}