package com.blooddonation.service;

import com.blooddonation.model.Camp;
import com.blooddonation.repository.CampRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampService {

    private final CampRepository campRepository;

    public CampService(CampRepository campRepository) {
        this.campRepository = campRepository;
    }

    public Camp save(Camp camp) {
        return campRepository.save(camp);
    }

    public Optional<Camp> findById(Long id) {
        return campRepository.findById(id);
    }

    public List<Camp> findAll() {
        return campRepository.findAll();
    }

    public List<Camp> findUpcomingCamps() {
        return campRepository.findUpcomingCamps();
    }

    public List<Camp> findPastCamps() {
        return campRepository.findPastCamps();
    }

    public Camp update(Long id, Camp updatedCamp) {
        Camp existing = campRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Camp not found"));
        existing.setCampName(updatedCamp.getCampName());
        existing.setCampDate(updatedCamp.getCampDate());
        existing.setLocation(updatedCamp.getLocation());
        existing.setContactPerson(updatedCamp.getContactPerson());
        existing.setContactPhone(updatedCamp.getContactPhone());
        existing.setRequiredBloodGroups(updatedCamp.getRequiredBloodGroups());
        existing.setDescription(updatedCamp.getDescription());
        return campRepository.save(existing);
    }

    public void deleteById(Long id) {
        campRepository.deleteById(id);
    }

    public long getCount() {
        return campRepository.count();
    }

    public long getUpcomingCount() {
        return campRepository.countUpcoming();
    }
}
