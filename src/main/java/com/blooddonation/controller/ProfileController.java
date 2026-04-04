package com.blooddonation.controller;

import com.blooddonation.model.User;
import com.blooddonation.service.DonationService;
import com.blooddonation.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;
    private final DonationService donationService;

    public ProfileController(UserService userService, DonationService donationService) {
        this.userService = userService;
        this.donationService = donationService;
    }

    @GetMapping
    public String viewProfile(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        model.addAttribute("user", user);
        model.addAttribute("donations", donationService.findByUserId(user.getId()));
        return "donor/profile";
    }

    @GetMapping("/edit")
    public String editProfileForm(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        model.addAttribute("user", user);
        return "donor/edit-profile";
    }

    @PostMapping("/edit")
    public String updateProfile(Authentication authentication,
                                User updatedUser,
                                RedirectAttributes redirectAttributes) {
        String username = authentication.getName();
        User existing = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userService.updateProfile(existing.getId(), updatedUser);
        redirectAttributes.addFlashAttribute("successMessage", "Profile updated successfully!");
        return "redirect:/profile";
    }
}
