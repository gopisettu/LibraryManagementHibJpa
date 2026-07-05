package com.library.service;

import com.library.dao.AuthorDao;
import com.library.dao.BookDao;
import com.library.dao.MemberDao;
import com.library.dao.impl.AuthorDaoImpl;
import com.library.dao.impl.BookDaoImpl;
import com.library.dao.impl.MemberDaoImpl;
import com.library.model.Author;
import com.library.model.Book;
import com.library.model.Member;

import java.util.List;

public class LibraryService {

    private BookDao bookDao = new BookDaoImpl();
    private AuthorDao authorDao= new AuthorDaoImpl();
    private MemberDao memberDao=new MemberDaoImpl();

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
}