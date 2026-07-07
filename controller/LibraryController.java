package com.library.controller;

import com.library.dto.EventRegistrationDto;
import com.library.enums.Genre;
import com.library.enums.Status;
import com.library.model.Author;
import com.library.model.Book;
import com.library.model.EventRegistration;
import com.library.model.Member;
import com.library.service.LibraryService;


import java.util.List;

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

    public Author findAuthorById(int id) {
        return libraryService.findAuthorById(id);
    }

    public Book findBookById(int id) {
        return libraryService.findBookById(id);
    }

    public Member findMemberById(int id) {
        return libraryService.findMemberById(id);
    }

    public List<Author> findAllAuthor() {
        return libraryService.findAllAuthor();
    }

    public List<Book> findAllBooks() {
        return libraryService.findAllBooks();
    }

    public List<Member> findAllMembers() {
        return libraryService.findAllMembers();
    }

    public Book updateBook(Book book) {
        return libraryService.updateBook(book);
    }

    public Member updateMember(Member member) {
        return libraryService.updateMember(member);
    }

    public void deleteBook(int bookId) {
        libraryService.deleteBook(bookId);
    }

    public void deleteAuthor(int authorId) {
         libraryService.deleteAuthor(authorId);
    }

    public void deleteMember(int memberId) {
        libraryService.deleteMember(memberId);
    }

    public List<Book> findBookByAuthor(int authorId) {
        return libraryService.findBookByAuthor(authorId);
    }

    public List<Book> findBorrowedBooks(int memberId) {
        return libraryService.findBorrowedBooks(memberId);
    }

    public List<Book> filterBooks(Genre genre, Status status, int year, int authorId,String title) {
        return libraryService.filterBooks(genre,status,year, authorId,title);
    }

    public List<EventRegistrationDto> findRegistrationsForEvent(long eventId) {
        return libraryService.findRegistrationsForEvent(eventId);
    }

    public List<EventRegistrationDto> findNoShowsForEvent(long eventId) {
        return libraryService.findNoShowsForEvent(eventId);
    }

    public Author updateAuthor(Author author) {
        return libraryService.updateAuthor(author);
    }
}