package com.library.controller;

import com.library.model.Author;
import com.library.model.Book;
import com.library.model.Member;
import com.library.service.LibraryService;

public class LibraryController {

    private LibraryService libraryService;

    public LibraryController() {
        libraryService = new LibraryService();
    }

    public Book saveBook(Book book) {
        return libraryService.saveBook(book);
    }

    public Author saveAuthor(Author author) {
        return libraryService.saveAuthor(author);
    }

    public Member saveMember(Member member) {
        return libraryService.saveMember(member);
    }
}