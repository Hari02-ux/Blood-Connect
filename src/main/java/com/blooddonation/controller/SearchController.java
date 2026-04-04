package com.blooddonation.controller;

import com.blooddonation.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/search")
public class SearchController {

    private final UserService userService;

    public SearchController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String searchDonors(@RequestParam(required = false) String bloodGroup,
                               @RequestParam(required = false) String area,
                               Model model) {
        if (bloodGroup != null || area != null) {
            model.addAttribute("donors", userService.searchDonors(bloodGroup, area));
            model.addAttribute("searched", true);
        }
        model.addAttribute("selectedBloodGroup", bloodGroup);
        model.addAttribute("selectedArea", area);
        return "search";
    }
}
