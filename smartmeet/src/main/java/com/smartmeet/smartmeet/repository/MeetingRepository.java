package com.smartmeet.smartmeet.repository;

import com.smartmeet.smartmeet.model.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
}
