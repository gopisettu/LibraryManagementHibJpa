package com.library.dao.impl;

import com.library.dao.MemberDao;
import com.library.libraryConfig.LibraryConfig;
import com.library.model.Book;
import com.library.model.Member;
import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class MemberDaoImpl implements MemberDao {
    private SessionFactory sessionFactory;

    public MemberDaoImpl() {
        sessionFactory = LibraryConfig.getSessionFactory();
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
    public Member findMemberById(int id) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction=session.beginTransaction();
            Member member= session.find(Member.class,id);
            transaction.commit();
            return member;
        }catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Member> findAllMembers() {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction=session.beginTransaction();

            List<Member> member=session.createQuery("FROM Member",Member.class).getResultList();
            transaction.commit();
            return member;
        }catch (Exception e) {

            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public Member updateMember(Member member) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction= session.beginTransaction();
            session.update(member);
            transaction.commit();
            return member;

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
    public void deleteMember(Member member) {
        Transaction transaction=null;
        try(Session session=sessionFactory.openSession()){
            transaction =session.beginTransaction();
            session.delete(member);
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
