package com.library.dao.impl;

import com.library.dao.LibraryDao;
import com.library.libraryConfig.LibraryConfig;
import com.library.model.Author;
import com.library.model.Book;
import com.library.model.Member;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class LibraryDaoImpl implements LibraryDao {

    private SessionFactory sessionFactory;

    public LibraryDaoImpl() {
        sessionFactory = LibraryConfig.getSessionFactory();
    }

    @Override
    public Book saveBook(Book book) {

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            session.persist(book);

            transaction.commit();

            return book;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public Member saveMember(Member member) {

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            session.persist(member);

            transaction.commit();

            return member;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public Author saveAuthor(Author author) {

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            session.persist(author);

            transaction.commit();

            return author;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }
}