package com.blooddonation.controller;

import com.blooddonation.service.CampService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/camps")
public class CampController {

    private final CampService campService;

    public CampController(CampService campService) {
        this.campService = campService;
    }

    @GetMapping
    public String listCamps(Model model) {
        model.addAttribute("upcomingCamps", campService.findUpcomingCamps());
        model.addAttribute("pastCamps", campService.findPastCamps());
        return "camps/list";
    }

    @GetMapping("/{id}")
    public String viewCamp(@PathVariable Long id, Model model) {
        model.addAttribute("camp", campService.findById(id)
                .orElseThrow(() -> new RuntimeException("Camp not found")));
        return "camps/view";
    }
}
