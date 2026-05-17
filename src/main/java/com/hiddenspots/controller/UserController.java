package com.hiddenspots.controller;

import com.hiddenspots.model.Role;
import com.hiddenspots.model.User;
import com.hiddenspots.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String nom,
            @RequestParam String email,
            @RequestParam String motDePasse,
            @RequestParam String role,
            @RequestParam(required = false) String region,
            Model model) {
        try {
            User user = new User();
            user.setNom(nom);
            user.setEmail(email);
            user.setMotDePasse(motDePasse);
            user.setRole(Role.valueOf(role));
            user.setRegion(region);
            userService.inscrire(user);
            return "redirect:/login";
        } catch (Exception e) {
            model.addAttribute("erreur", "Email déjà utilisé ou données invalides.");
            return "register";
        }
    }

    @GetMapping("/api/users/{id}")
    @ResponseBody
    public ResponseEntity<?> getProfile(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(userService.getById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}