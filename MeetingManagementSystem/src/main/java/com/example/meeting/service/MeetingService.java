package com.example.meeting.service;
import com.example.meeting.model.Meeting;
import com.example.meeting.repository.MeetingRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class MeetingService {
    private final MeetingRepository repository;
    public MeetingService(MeetingRepository repository) { this.repository = repository; }
    public List<Meeting> getAll() { return repository.findAll(); }
    public List<Meeting> getUpcoming() { return repository.findByMeetingDateTimeAfterOrderByMeetingDateTimeAsc(LocalDateTime.now()); }
    public Meeting getById(Long id) { return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Meeting not found")); }
    public Meeting save(Meeting meeting) { return repository.save(meeting); }
    public void delete(Long id) { repository.deleteById(id); }
    public long countAll() { return repository.count(); }
    public long countUpcoming() { return getUpcoming().size(); }
}
