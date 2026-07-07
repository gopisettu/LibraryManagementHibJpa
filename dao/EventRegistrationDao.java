package com.library.dao;

import com.library.model.EventRegistration;

import java.util.List;

public interface EventRegistrationDao {
    List<EventRegistration> findRegistrationsForEvent(long eventId);

    List<EventRegistration> findNoShowsForEvent(long eventId);
}
