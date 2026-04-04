package com.blooddonation.config;

import com.blooddonation.model.Camp;
import com.blooddonation.model.Donation;
import com.blooddonation.model.User;
import com.blooddonation.repository.CampRepository;
import com.blooddonation.repository.DonationRepository;
import com.blooddonation.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CampRepository campRepository;
    private final DonationRepository donationRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, CampRepository campRepository,
                           DonationRepository donationRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.campRepository = campRepository;
        this.donationRepository = donationRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // ── Create Admin ──
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setFullName("System Administrator");
        admin.setRole("ADMIN");
        admin.setBloodGroup("O+");
        admin.setAge(35);
        admin.setPhone("9876543210");
        admin.setArea("Central Delhi");
        userRepository.save(admin);

        // ── Create Sample Donors ──
        User donor1 = new User();
        donor1.setUsername("rahul");
        donor1.setPassword(passwordEncoder.encode("pass123"));
        donor1.setFullName("Rahul Sharma");
        donor1.setRole("DONOR");
        donor1.setBloodGroup("A+");
        donor1.setAge(28);
        donor1.setPhone("9123456780");
        donor1.setArea("Connaught Place");
        donor1.setLastDonationDate(LocalDate.of(2025, 12, 15));
        userRepository.save(donor1);

        User donor2 = new User();
        donor2.setUsername("priya");
        donor2.setPassword(passwordEncoder.encode("pass123"));
        donor2.setFullName("Priya Patel");
        donor2.setRole("DONOR");
        donor2.setBloodGroup("B+");
        donor2.setAge(25);
        donor2.setPhone("9234567890");
        donor2.setArea("Andheri West");
        donor2.setLastDonationDate(LocalDate.of(2026, 1, 20));
        userRepository.save(donor2);

        User donor3 = new User();
        donor3.setUsername("amit");
        donor3.setPassword(passwordEncoder.encode("pass123"));
        donor3.setFullName("Amit Kumar");
        donor3.setRole("DONOR");
        donor3.setBloodGroup("O-");
        donor3.setAge(32);
        donor3.setPhone("9345678901");
        donor3.setArea("Koramangala");
        userRepository.save(donor3);

        User donor4 = new User();
        donor4.setUsername("sneha");
        donor4.setPassword(passwordEncoder.encode("pass123"));
        donor4.setFullName("Sneha Reddy");
        donor4.setRole("DONOR");
        donor4.setBloodGroup("AB+");
        donor4.setAge(24);
        donor4.setPhone("9456789012");
        donor4.setArea("Hitech City");
        userRepository.save(donor4);

        User donor5 = new User();
        donor5.setUsername("vikram");
        donor5.setPassword(passwordEncoder.encode("pass123"));
        donor5.setFullName("Vikram Singh");
        donor5.setRole("DONOR");
        donor5.setBloodGroup("A+");
        donor5.setAge(30);
        donor5.setPhone("9567890123");
        donor5.setArea("Connaught Place");
        donor5.setLastDonationDate(LocalDate.of(2026, 2, 10));
        userRepository.save(donor5);

        // ── Create Sample Camps ──
        Camp camp1 = new Camp();
        camp1.setCampName("Red Cross Blood Drive");
        camp1.setCampDate(LocalDate.now().plusDays(7));
        camp1.setLocation("Red Cross Bhawan, Connaught Place, Delhi");
        camp1.setContactPerson("Dr. Meena Gupta");
        camp1.setContactPhone("011-23456789");
        camp1.setRequiredBloodGroups("A+, B+, O+, O-");
        camp1.setDescription("Annual blood donation drive organized by Indian Red Cross Society. Free health checkup for all donors.");
        campRepository.save(camp1);

        Camp camp2 = new Camp();
        camp2.setCampName("City Hospital Blood Camp");
        camp2.setCampDate(LocalDate.now().plusDays(14));
        camp2.setLocation("City Hospital, Andheri West, Mumbai");
        camp2.setContactPerson("Dr. Rajesh Kapoor");
        camp2.setContactPhone("022-34567890");
        camp2.setRequiredBloodGroups("All Groups");
        camp2.setDescription("Monthly blood donation camp. Refreshments and certificate provided to all donors.");
        campRepository.save(camp2);

        Camp camp3 = new Camp();
        camp3.setCampName("University Blood Donation Camp");
        camp3.setCampDate(LocalDate.now().plusDays(21));
        camp3.setLocation("Delhi University, North Campus, Delhi");
        camp3.setContactPerson("Prof. Anita Desai");
        camp3.setContactPhone("011-45678901");
        camp3.setRequiredBloodGroups("O-, AB+, B-");
        camp3.setDescription("Student-organized blood donation camp. Open to all university students and staff.");
        campRepository.save(camp3);

        Camp camp4 = new Camp();
        camp4.setCampName("Tech Park Health Drive");
        camp4.setCampDate(LocalDate.now().plusDays(30));
        camp4.setLocation("Embassy Tech Park, Koramangala, Bangalore");
        camp4.setContactPerson("Dr. Suresh Nair");
        camp4.setContactPhone("080-56789012");
        camp4.setRequiredBloodGroups("A-, B+, O+");
        camp4.setDescription("Corporate blood donation camp for IT professionals. Free hemoglobin testing included.");
        campRepository.save(camp4);

        Camp pastCamp = new Camp();
        pastCamp.setCampName("Republic Day Blood Drive");
        pastCamp.setCampDate(LocalDate.of(2026, 1, 26));
        pastCamp.setLocation("India Gate, New Delhi");
        pastCamp.setContactPerson("Dr. Arun Joshi");
        pastCamp.setContactPhone("011-67890123");
        pastCamp.setRequiredBloodGroups("All Groups");
        pastCamp.setDescription("Special blood donation camp organized on Republic Day.");
        campRepository.save(pastCamp);

        // ── Create Sample Donations ──
        Donation d1 = new Donation();
        d1.setUserId(donor1.getId());
        d1.setCampId(pastCamp.getId());
        d1.setDonationDate(LocalDate.of(2025, 12, 15));
        d1.setVolumeMl(450);
        d1.setRemarks("Successful donation. Donor in good health.");
        donationRepository.save(d1);

        Donation d2 = new Donation();
        d2.setUserId(donor2.getId());
        d2.setCampId(pastCamp.getId());
        d2.setDonationDate(LocalDate.of(2026, 1, 20));
        d2.setVolumeMl(350);
        d2.setRemarks("First-time donor. Completed successfully.");
        donationRepository.save(d2);

        Donation d3 = new Donation();
        d3.setUserId(donor5.getId());
        d3.setCampId(pastCamp.getId());
        d3.setDonationDate(LocalDate.of(2026, 2, 10));
        d3.setVolumeMl(450);
        d3.setRemarks("Regular donor. All vitals normal.");
        donationRepository.save(d3);

        System.out.println("═══════════════════════════════════════════════");
        System.out.println("  ✅ Sample data initialized successfully!");
        System.out.println("  👤 Admin  → username: admin  | password: admin123");
        System.out.println("  🩸 Donor  → username: rahul  | password: pass123");
        System.out.println("  🩸 Donor  → username: priya  | password: pass123");
        System.out.println("═══════════════════════════════════════════════");
    }
}
