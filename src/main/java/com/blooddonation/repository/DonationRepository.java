package com.blooddonation.repository;

import com.blooddonation.model.Donation;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class DonationRepository {

    private final Map<Long, Donation> donations = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Donation save(Donation donation) {
        if (donation.getId() == null) {
            donation.setId(idCounter.getAndIncrement());
        }
        donations.put(donation.getId(), donation);
        return donation;
    }

    public Optional<Donation> findById(Long id) {
        return Optional.ofNullable(donations.get(id));
    }

    public List<Donation> findAll() {
        return new ArrayList<>(donations.values());
    }

    public List<Donation> findByUserId(Long userId) {
        return donations.values().stream()
                .filter(d -> d.getUserId().equals(userId))
                .sorted(Comparator.comparing(Donation::getDonationDate).reversed())
                .collect(Collectors.toList());
    }

    public List<Donation> findByCampId(Long campId) {
        return donations.values().stream()
                .filter(d -> d.getCampId().equals(campId))
                .collect(Collectors.toList());
    }

    public void deleteById(Long id) {
        donations.remove(id);
    }

    public long count() {
        return donations.size();
    }
}
