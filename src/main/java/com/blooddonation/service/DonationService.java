package com.blooddonation.service;

import com.blooddonation.model.Camp;
import com.blooddonation.model.Donation;
import com.blooddonation.model.User;
import com.blooddonation.repository.DonationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DonationService {

    private final DonationRepository donationRepository;
    private final UserService userService;
    private final CampService campService;

    public DonationService(DonationRepository donationRepository, UserService userService, CampService campService) {
        this.donationRepository = donationRepository;
        this.userService = userService;
        this.campService = campService;
    }

    public Donation save(Donation donation) {
        Donation saved = donationRepository.save(donation);
        // Update donor's last donation date
        userService.findById(donation.getUserId()).ifPresent(user -> {
            user.setLastDonationDate(donation.getDonationDate());
            userService.saveDirectly(user);
        });
        return saved;
    }

    public Optional<Donation> findById(Long id) {
        return donationRepository.findById(id);
    }

    public List<Donation> findAll() {
        List<Donation> donations = donationRepository.findAll();
        enrichDonations(donations);
        return donations;
    }

    public List<Donation> findByUserId(Long userId) {
        List<Donation> donations = donationRepository.findByUserId(userId);
        enrichDonations(donations);
        return donations;
    }

    public List<Donation> findByCampId(Long campId) {
        List<Donation> donations = donationRepository.findByCampId(campId);
        enrichDonations(donations);
        return donations;
    }

    public void deleteById(Long id) {
        donationRepository.deleteById(id);
    }

    public long getCount() {
        return donationRepository.count();
    }

    private void enrichDonations(List<Donation> donations) {
        for (Donation d : donations) {
            userService.findById(d.getUserId()).ifPresent(user -> {
                d.setDonorName(user.getFullName());
                d.setDonorBloodGroup(user.getBloodGroup());
            });
            campService.findById(d.getCampId()).ifPresent(camp -> {
                d.setCampName(camp.getCampName());
            });
        }
    }
}
