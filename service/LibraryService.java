package com.library.service;

import com.library.dao.AuthorDao;
import com.library.dao.BookDao;
import com.library.dao.EventRegistrationDao;
import com.library.dao.MemberDao;
import com.library.dao.impl.AuthorDaoImpl;
import com.library.dao.impl.BookDaoImpl;
import com.library.dao.impl.EventRegistrationDaoImpl;
import com.library.dao.impl.MemberDaoImpl;
import com.library.dto.EventRegistrationDto;
import com.library.enums.Genre;
import com.library.enums.Status;
import com.library.mapper.EventRegistrationMapper;
import com.library.model.Author;
import com.library.model.Book;
import com.library.model.EventRegistration;
import com.library.model.Member;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private BookDao bookDao = new BookDaoImpl();
    private AuthorDao authorDao= new AuthorDaoImpl();
    private MemberDao memberDao=new MemberDaoImpl();
    private EventRegistrationDao eventRegistrationDao=new EventRegistrationDaoImpl();

    public Book saveBook(Book book) {
        return bookDao.saveBook(book);
    }

    public Author saveAuthor(Author author) {
        return authorDao.saveAuthor(author);
    }

    public Member saveMember(Member member) {
        return memberDao.saveMember(member);
    }

    public Author findAuthorById(int id) {
        return  authorDao.findAuthorById(id);
    }

    public Book findBookById(int id) {
        return bookDao.findBookById(id);
    }

    public Member findMemberById(int id) {
        return  memberDao.findMemberById(id);
    }

    public List<Author> findAllAuthor() {
        return authorDao.findAllAuthor();
    }

    public List<Book> findAllBooks() {
        return bookDao.findAllBooks();
    }

    public List<Member> findAllMembers() {
        return memberDao.findAllMembers();
    }

    public Book updateBook(Book book) {
        return bookDao.updateBook(book);
    }

    public Member updateMember(Member member) {
        return  memberDao.updateMember(member);
    }

    public void deleteBook(int bookId) {
        Book book=bookDao.findBookById(bookId);
        if(book ==null){
            throw new RuntimeException("Book not found for Book Id "+bookId);
        }

         bookDao.deleteBook(book);
    }

    public void deleteAuthor(int authorId) {
        Author author=authorDao.findAuthorById(authorId);
        if(author == null){
            throw new RuntimeException("Author not found for Author Id "+authorId);
        }
        authorDao.deleteAuthor(author);
    }

    public void deleteMember(int memberId) {
        Member member=memberDao.findMemberById(memberId);
        if( member== null){
            throw  new RuntimeException(("Member not found for Memeber Id "+memberId));

        }
        memberDao.deleteMember(member);
    }

    public List<Book> findBookByAuthor(int authorId) {
        return  bookDao.findBookByAuthor(authorId);
    }

    public List<Book> findBorrowedBooks(int memberId) {
        return bookDao.findBorrowedBooks(memberId);
    }

    public List<Book> filterBooks(Genre genre, Status status, int year, int authorId, String title) {
        return bookDao. filterBooks(genre,status,year, authorId,title);
    }

    public List<EventRegistrationDto> findRegistrationsForEvent(long eventId) {
        List<EventRegistration> eventRegistrations = eventRegistrationDao.findRegistrationsForEvent(eventId);

                return eventRegistrations.stream()
                .map(EventRegistrationMapper::toDto)
                .toList();

    }

    public List<EventRegistrationDto> findNoShowsForEvent(long eventId) {

        List<EventRegistration> eventRegistrations =
                eventRegistrationDao.findNoShowsForEvent(eventId);

        List<EventRegistrationDto> eventRegistrationDtos = new ArrayList<>();

        for (EventRegistration registration : eventRegistrations) {
            eventRegistrationDtos.add(EventRegistrationMapper.toDto(registration));
        }

        return eventRegistrationDtos;
        //        return eventRegistrations.stream()
//                .map(EventRegistrationMapper::toDto)
//                .toList();
    }

    public Author updateAuthor(Author author) {
        return authorDao.updateAuthor(author);
    }
}