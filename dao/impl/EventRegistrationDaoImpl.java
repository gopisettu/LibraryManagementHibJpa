package com.library.dao.impl;

import com.library.dao.EventRegistrationDao;
import com.library.enums.AttendanceStatus;
import com.library.libraryConfig.LibraryConfig;
import com.library.model.EventRegistration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Queue;

public class EventRegistrationDaoImpl implements EventRegistrationDao {
    private SessionFactory sessionFactory;
    Transaction transaction=null;
    public EventRegistrationDaoImpl(){
        sessionFactory= LibraryConfig.getSessionFactory();
    }
    @Override
    public List<EventRegistration> findRegistrationsForEvent(long eventId) {
        try(Session session=sessionFactory.openSession()){
            String jpql = """
                FROM EventRegistration e WHERE e.event.id = :eventId
                """;

            Query<EventRegistration>queue=session.createQuery(jpql,EventRegistration.class);
            queue.setParameter("eventId",eventId);
           List<EventRegistration> eventRegistrations= queue.getResultList();

           return  eventRegistrations;


        }
        catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }

    }

    @Override
    public List<EventRegistration> findNoShowsForEvent(long eventId) {
        try(Session session=sessionFactory.openSession()){
            String jpql = """
                FROM EventRegistration e WHERE e.event.id = :eventId AND e.attendanceStatus=:status
                """;

            Query<EventRegistration>queue=session.createQuery(jpql,EventRegistration.class);
            queue.setParameter("eventId",eventId);
            queue.setParameter("status", AttendanceStatus.NO_SHOW);
            List<EventRegistration> eventRegistrations= queue.getResultList();

            return  eventRegistrations;


        }
        catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }
}
