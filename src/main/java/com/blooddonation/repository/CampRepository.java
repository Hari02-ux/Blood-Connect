package com.blooddonation.repository;

import com.blooddonation.model.Camp;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class CampRepository {

    private final Map<Long, Camp> camps = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Camp save(Camp camp) {
        if (camp.getId() == null) {
            camp.setId(idCounter.getAndIncrement());
        }
        camps.put(camp.getId(), camp);
        return camp;
    }

    public Optional<Camp> findById(Long id) {
        return Optional.ofNullable(camps.get(id));
    }

    public List<Camp> findAll() {
        return new ArrayList<>(camps.values());
    }

    public List<Camp> findUpcomingCamps() {
        LocalDate today = LocalDate.now();
        return camps.values().stream()
                .filter(c -> c.getCampDate() != null && !c.getCampDate().isBefore(today))
                .sorted(Comparator.comparing(Camp::getCampDate))
                .collect(Collectors.toList());
    }

    public List<Camp> findPastCamps() {
        LocalDate today = LocalDate.now();
        return camps.values().stream()
                .filter(c -> c.getCampDate() != null && c.getCampDate().isBefore(today))
                .sorted(Comparator.comparing(Camp::getCampDate).reversed())
                .collect(Collectors.toList());
    }

    public void deleteById(Long id) {
        camps.remove(id);
    }

    public long count() {
        return camps.size();
    }

    public long countUpcoming() {
        LocalDate today = LocalDate.now();
        return camps.values().stream()
                .filter(c -> c.getCampDate() != null && !c.getCampDate().isBefore(today))
                .count();
    }
}
