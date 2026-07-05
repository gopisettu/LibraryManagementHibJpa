package com.library.service;

import com.library.dao.LibraryDao;
import com.library.dao.impl.LibraryDaoImpl;
import com.library.model.Author;
import com.library.model.Book;
import com.library.model.Member;

public class LibraryService {

    private LibraryDao libraryDao = new LibraryDaoImpl();

    public Book saveBook(Book book) {
        return libraryDao.saveBook(book);
    }

    public Author saveAuthor(Author author) {
        return libraryDao.saveAuthor(author);
    }

    public Member saveMember(Member member) {
        return libraryDao.saveMember(member);
    }
}