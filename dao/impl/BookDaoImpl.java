package com.library.dao.impl;

import com.library.dao.BookDao;
import com.library.libraryConfig.LibraryConfig;
import com.library.model.Author;
import com.library.model.Book;
import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class BookDaoImpl implements BookDao {
    private SessionFactory sessionFactory;

    public BookDaoImpl() {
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
    public Book findBookById(int id) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction=session.beginTransaction();
            Book book= session.find(Book.class,id);
            transaction.commit();
            return book;
        }catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Book> findAllBooks() {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction=session.beginTransaction();

            List<Book> book=session.createQuery("FROM Book",Book.class).getResultList();
            transaction.commit();
            return book;
        }catch (Exception e) {

            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public Book updateBook(Book book) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction= session.beginTransaction();
            session.update(book);
            transaction.commit();
            return book;

        }
        catch (Exception e) {

            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteBook(Book book) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction =session.beginTransaction();
            session.delete(book);
            transaction.commit();
        }
        catch (Exception e){
            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);

        }
    }
}
