package com.hiddenspots.controller;

import com.hiddenspots.model.Region;
import com.hiddenspots.service.ConseilService;
import com.hiddenspots.service.RegionService;
import com.hiddenspots.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {

    private final ConseilService conseilService;
    private final RegionService regionService;
    private final UserService userService;

    public PageController(ConseilService conseilService,
                          RegionService regionService,
                          UserService userService) {
        this.conseilService = conseilService;
        this.regionService = regionService;
        this.userService = userService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("conseils", conseilService.findAll());
        return "home";
    }

    @GetMapping("/villes")
    public String villes(Model model) {
        model.addAttribute("regions", regionService.findAll());
        return "villes";
    }

    @GetMapping("/villes/{id}")
    public String villeDetail(@PathVariable Long id, Model model) {
        Region region = regionService.findById(id);
        model.addAttribute("region", region);
        model.addAttribute("conseils", conseilService.findByRegion(region.getNom()));
        model.addAttribute("locaux", userService.findLocalsByRegion(region.getNom()));
        return "ville-detail";
    }
    @GetMapping("/mes-conversations")
    public String mesConversations(Model model, Authentication auth) {
        model.addAttribute("currentUser", auth.getName());
        return "conversations";
    }
    @GetMapping("/about")
    public String about() { return "about"; }

    @GetMapping("/register")
    public String register() { return "register"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/conseils/publier")
    public String conseilForm(Model model, Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }
        model.addAttribute("regions", regionService.findAll());
        return "conseil-form";
    }
}