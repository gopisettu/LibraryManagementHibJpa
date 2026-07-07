package com.library.mapper;

import com.library.dto.EventRegistrationDto;
import com.library.model.EventRegistration;

public class EventRegistrationMapper {

    public static EventRegistrationDto toDto(EventRegistration registration) {

        return new EventRegistrationDto(

                registration.getId(),
                registration.getMember().getName(),
                registration.getEvent().getTitle(),
                registration.getAttendanceStatus(),
                registration.getRegisteredAt()

        );
    }

}