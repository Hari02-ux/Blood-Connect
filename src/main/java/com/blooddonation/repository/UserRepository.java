package com.blooddonation.repository;

import com.blooddonation.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class UserRepository {

    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idCounter.getAndIncrement());
        }
        users.put(user.getId(), user);
        return user;
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public Optional<User> findByUsername(String username) {
        return users.values().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public List<User> findAllDonors() {
        return users.values().stream()
                .filter(u -> "DONOR".equals(u.getRole()))
                .collect(Collectors.toList());
    }

    public List<User> findDonorsByBloodGroupAndArea(String bloodGroup, String area) {
        return users.values().stream()
                .filter(u -> "DONOR".equals(u.getRole()))
                .filter(u -> (bloodGroup == null || bloodGroup.isEmpty() || bloodGroup.equals(u.getBloodGroup())))
                .filter(u -> (area == null || area.isEmpty() || (u.getArea() != null && u.getArea().toLowerCase().contains(area.toLowerCase()))))
                .collect(Collectors.toList());
    }

    public boolean existsByUsername(String username) {
        return users.values().stream()
                .anyMatch(u -> u.getUsername().equalsIgnoreCase(username));
    }

    public void deleteById(Long id) {
        users.remove(id);
    }

    public long count() {
        return users.values().stream()
                .filter(u -> "DONOR".equals(u.getRole()))
                .count();
    }

    public Map<String, Long> countByBloodGroup() {
        return users.values().stream()
                .filter(u -> "DONOR".equals(u.getRole()))
                .filter(u -> u.getBloodGroup() != null)
                .collect(Collectors.groupingBy(User::getBloodGroup, Collectors.counting()));
    }
}
