package com.library.dao.impl;

import com.library.dao.BookDao;
import com.library.enums.Genre;
import com.library.enums.Status;
import com.library.libraryConfig.LibraryConfig;
import com.library.model.Author;
import com.library.model.Book;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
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

    @Override
    public List<Book> findBookByAuthor(int authorId) {
        String hql=" from Book b where b.author.id=: authId ";
        try(Session session= sessionFactory.openSession()){
            Query<Book> query = session.createQuery(hql, Book.class);
          query.setParameter("authId",authorId);
            List<Book>book=query.getResultList();
            return book;

        }
        catch (Exception e){
            throw  new RuntimeException(e);
        }
    }

    @Override
    public List<Book> findBorrowedBooks(int memberId) {
        String hql=" from Book b where b.borrowedBy.id=: memId ";
        try(Session session= sessionFactory.openSession()){
            Query<Book> query = session.createQuery(hql, Book.class);
            query.setParameter("memId",memberId);
            List<Book>book=query.getResultList();
            return book;

        }
        catch (Exception e){
            throw  new RuntimeException(e);
        }
    }

    @Override
    public List<Book> filterBooks(Genre genre, Status status, int year, int authorId, String title) {

        try (Session session = sessionFactory.openSession()) {

            CriteriaBuilder cb = session.getCriteriaBuilder();

            CriteriaQuery<Book> cq = cb.createQuery(Book.class);

            Root<Book> root = cq.from(Book.class);

            List<Predicate> predicates = new ArrayList<>();

            if (genre != null) {
                predicates.add(cb.equal(root.get("genre"), genre));
            }

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            if (year != 0) {
                predicates.add(cb.equal(root.get("publishedYear"), year));
            }

            if (authorId != 0) {
                predicates.add(cb.equal(root.get("author").get("id"), authorId));
            }

            if (title != null && !title.trim().isEmpty()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("title")),
                                "%" + title.toLowerCase() + "%"
                        )
                );
            }

            cq.where(predicates.toArray(new Predicate[0]));

            Query<Book> query = session.createQuery(cq);

            return query.getResultList();
        }
    }
}
