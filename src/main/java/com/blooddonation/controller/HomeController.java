package com.blooddonation.controller;

import com.blooddonation.model.User;
import com.blooddonation.service.CampService;
import com.blooddonation.service.DonationService;
import com.blooddonation.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final UserService userService;
    private final CampService campService;
    private final DonationService donationService;

    public HomeController(UserService userService, CampService campService, DonationService donationService) {
        this.userService = userService;
        this.campService = campService;
        this.donationService = donationService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("donorCount", userService.getDonorCount());
        model.addAttribute("campCount", campService.getCount());
        model.addAttribute("donationCount", donationService.getCount());
        model.addAttribute("upcomingCamps", campService.findUpcomingCamps());
        return "home";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        model.addAttribute("user", user);

        if ("ADMIN".equals(user.getRole())) {
            model.addAttribute("donorCount", userService.getDonorCount());
            model.addAttribute("campCount", campService.getCount());
            model.addAttribute("upcomingCampCount", campService.getUpcomingCount());
            model.addAttribute("donationCount", donationService.getCount());
            model.addAttribute("bloodGroupCounts", userService.getBloodGroupCounts());
            model.addAttribute("upcomingCamps", campService.findUpcomingCamps());
            model.addAttribute("recentDonations", donationService.findAll());
            return "admin/dashboard";
        } else {
            model.addAttribute("upcomingCamps", campService.findUpcomingCamps());
            model.addAttribute("myDonations", donationService.findByUserId(user.getId()));
            return "donor/dashboard";
        }
    }
}
