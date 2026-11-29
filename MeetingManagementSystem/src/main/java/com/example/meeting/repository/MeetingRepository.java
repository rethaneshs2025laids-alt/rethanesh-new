package com.example.meeting.repository;
import com.example.meeting.model.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findByMeetingDateTimeAfterOrderByMeetingDateTimeAsc(LocalDateTime dateTime);
}
