package com.blooddonation.service;

import com.blooddonation.model.User;
import com.blooddonation.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("DONOR");
        }
        return userRepository.save(user);
    }

    public User saveDirectly(User user) {
        return userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> findAllDonors() {
        return userRepository.findAllDonors();
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public List<User> searchDonors(String bloodGroup, String area) {
        return userRepository.findDonorsByBloodGroupAndArea(bloodGroup, area);
    }

    public User updateProfile(Long id, User updatedUser) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        existing.setFullName(updatedUser.getFullName());
        existing.setBloodGroup(updatedUser.getBloodGroup());
        existing.setAge(updatedUser.getAge());
        existing.setPhone(updatedUser.getPhone());
        existing.setArea(updatedUser.getArea());
        existing.setLastDonationDate(updatedUser.getLastDonationDate());
        return userRepository.save(existing);
    }

    public long getDonorCount() {
        return userRepository.count();
    }

    public Map<String, Long> getBloodGroupCounts() {
        return userRepository.countByBloodGroup();
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
