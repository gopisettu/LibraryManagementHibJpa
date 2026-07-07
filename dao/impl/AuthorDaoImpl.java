package com.library.dao.impl;


import com.library.dao.AuthorDao;
import com.library.libraryConfig.LibraryConfig;
import com.library.model.Author;
import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class AuthorDaoImpl implements AuthorDao {

    private SessionFactory sessionFactory;

    public AuthorDaoImpl() {
        sessionFactory = LibraryConfig.getSessionFactory();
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

    @Override
    public Author findAuthorById(int id) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction=session.beginTransaction();
            Author author= session.find(Author.class,id);
            transaction.commit();
            return author;
        }catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Author> findAllAuthor() {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction=session.beginTransaction();
            List<Author> authors = session
                    .createQuery("FROM Author", Author.class)
                    .getResultList();


            transaction.commit();
            return authors;
        }catch (Exception e) {

            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteAuthor(Author author) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction =session.beginTransaction();
            session.delete(author);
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

    @Override
    public Author updateAuthor(Author author) {
        Transaction transaction=null;
        try(Session session= sessionFactory.openSession()){
            transaction=session.beginTransaction();
            session.update(author);
            transaction.commit();
            return author;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}