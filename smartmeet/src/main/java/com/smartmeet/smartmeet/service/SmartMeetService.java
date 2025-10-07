package com.smartmeet.smartmeet.service;

import com.smartmeet.smartmeet.model.Meeting;
import com.smartmeet.smartmeet.model.User;
import com.smartmeet.smartmeet.repository.MeetingRepository;
import com.smartmeet.smartmeet.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SmartMeetService {

    private final UserRepository userRepository;
    private final MeetingRepository meetingRepository;

    public SmartMeetService(UserRepository userRepository, MeetingRepository meetingRepository) {
        this.userRepository = userRepository;
        this.meetingRepository = meetingRepository;
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Compute common available slots among a list of user IDs
    public List<String> getCommonAvailableSlots(List<Long> userIds) {
        List<User> users = userRepository.findAllById(userIds);
        if (users.isEmpty()) return Collections.emptyList();

        // Start with the first user's slots
        Set<String> common = new HashSet<>(users.get(0).getAvailableSlots());

        // Intersect with other users' slots
        for (int i = 1; i < users.size(); i++) {
            common.retainAll(users.get(i).getAvailableSlots());
        }
        // Sort for readability
        return common.stream().sorted().collect(Collectors.toList());
    }

    // Schedule a meeting
    public Meeting scheduleMeeting(List<Long> userIds, String startTime, String endTime) {
        List<User> users = userRepository.findAllById(userIds);
        if (users.isEmpty()) throw new RuntimeException("No valid users found");

        // check if all users are available at startTime
        for (User u : users) {
            if (!u.getAvailableSlots().contains(startTime)) {
                throw new RuntimeException("User " + u.getName() + " is not available at " + startTime);
            }
        }

        // Create meeting
        Meeting meeting = new Meeting(users, startTime, endTime, "Scheduled");
        return meetingRepository.save(meeting);
    }
}
