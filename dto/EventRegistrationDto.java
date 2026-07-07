package com.library.dto;

import com.library.enums.AttendanceStatus;

import java.time.Instant;

public record EventRegistrationDto(

        long id,
        String memberName,
        String eventTitle,
        AttendanceStatus attendanceStatus,
        Instant registeredAt
) {
}
