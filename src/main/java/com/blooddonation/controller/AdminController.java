package com.blooddonation.controller;

import com.blooddonation.model.Camp;
import com.blooddonation.model.Donation;
import com.blooddonation.service.CampService;
import com.blooddonation.service.DonationService;
import com.blooddonation.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final CampService campService;
    private final DonationService donationService;

    public AdminController(UserService userService, CampService campService, DonationService donationService) {
        this.userService = userService;
        this.campService = campService;
        this.donationService = donationService;
    }

    // ── Donor Management ──

    @GetMapping("/donors")
    public String listDonors(Model model) {
        model.addAttribute("donors", userService.findAllDonors());
        return "admin/donors";
    }

    @GetMapping("/donors/{id}")
    public String viewDonor(@PathVariable Long id, Model model) {
        model.addAttribute("donor", userService.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor not found")));
        model.addAttribute("donations", donationService.findByUserId(id));
        return "admin/donor-detail";
    }

    // ── Camp Management ──

    @GetMapping("/camps")
    public String listCamps(Model model) {
        model.addAttribute("camps", campService.findAll());
        return "admin/camps";
    }

    @GetMapping("/camps/add")
    public String addCampForm(Model model) {
        model.addAttribute("camp", new Camp());
        return "admin/camp-form";
    }

    @PostMapping("/camps/add")
    public String addCamp(@Valid @ModelAttribute("camp") Camp camp,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/camp-form";
        }
        campService.save(camp);
        redirectAttributes.addFlashAttribute("successMessage", "Camp added successfully!");
        return "redirect:/admin/camps";
    }

    @GetMapping("/camps/edit/{id}")
    public String editCampForm(@PathVariable Long id, Model model) {
        model.addAttribute("camp", campService.findById(id)
                .orElseThrow(() -> new RuntimeException("Camp not found")));
        return "admin/camp-form";
    }

    @PostMapping("/camps/edit/{id}")
    public String updateCamp(@PathVariable Long id,
                             @Valid @ModelAttribute("camp") Camp camp,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/camp-form";
        }
        campService.update(id, camp);
        redirectAttributes.addFlashAttribute("successMessage", "Camp updated successfully!");
        return "redirect:/admin/camps";
    }

    @GetMapping("/camps/delete/{id}")
    public String deleteCamp(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        campService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Camp deleted successfully!");
        return "redirect:/admin/camps";
    }

    // ── Donation Management ──

    @GetMapping("/donations")
    public String listDonations(Model model) {
        model.addAttribute("donations", donationService.findAll());
        return "admin/donations";
    }

    @GetMapping("/donations/add")
    public String addDonationForm(Model model) {
        model.addAttribute("donation", new Donation());
        model.addAttribute("donors", userService.findAllDonors());
        model.addAttribute("camps", campService.findAll());
        return "admin/donation-form";
    }

    @PostMapping("/donations/add")
    public String addDonation(@Valid @ModelAttribute("donation") Donation donation,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("donors", userService.findAllDonors());
            model.addAttribute("camps", campService.findAll());
            return "admin/donation-form";
        }
        donationService.save(donation);
        redirectAttributes.addFlashAttribute("successMessage", "Donation recorded successfully!");
        return "redirect:/admin/donations";
    }

    @GetMapping("/donations/delete/{id}")
    public String deleteDonation(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        donationService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Donation record deleted!");
        return "redirect:/admin/donations";
    }

    // ── Reports ──

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("donorCount", userService.getDonorCount());
        model.addAttribute("donationCount", donationService.getCount());
        model.addAttribute("campCount", campService.getCount());
        model.addAttribute("upcomingCampCount", campService.getUpcomingCount());
        model.addAttribute("bloodGroupCounts", userService.getBloodGroupCounts());
        model.addAttribute("upcomingCamps", campService.findUpcomingCamps());
        model.addAttribute("allDonations", donationService.findAll());
        return "admin/reports";
    }
}
