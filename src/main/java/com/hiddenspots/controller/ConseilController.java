package com.hiddenspots.controller;
import jakarta.servlet.http.HttpServletRequest;
import com.hiddenspots.model.Categorie;
import com.hiddenspots.model.Conseil;
import com.hiddenspots.model.User;
import com.hiddenspots.repository.UserRepository;
import com.hiddenspots.service.ConseilService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ConseilController {

    private final ConseilService conseilService;
    private final UserRepository userRepository;

    public ConseilController(ConseilService conseilService, UserRepository userRepository) {
        this.conseilService = conseilService;
        this.userRepository = userRepository;
    }

    @PostMapping("/conseils/publier")
    public String publier(
            @RequestParam String titre,
            @RequestParam String contenu,
            @RequestParam String categorie,
            @RequestParam String regionCible,
            Authentication auth,
            Model model) {
        try {
            User auteur = userRepository.findByEmail(auth.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Conseil conseil = new Conseil();
            conseil.setTitre(titre);
            conseil.setContenu(contenu);
            conseil.setCategorie(Categorie.valueOf(categorie));
            conseil.setRegionCible(regionCible);

            conseilService.publierConseil(conseil, auteur.getId());
            return "redirect:/";
        } catch (IllegalStateException e) {
            model.addAttribute("erreur", e.getMessage());
            return "conseil-form";
        }
    }

    @PostMapping("/conseils/{id}/like")
    public String like(@PathVariable Long id,
                       HttpServletRequest request) {
        conseilService.likerConseil(id);
        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/");
    }

    @GetMapping("/api/conseils/region/{region}")
    @ResponseBody
    public ResponseEntity<?> getByRegion(@PathVariable String region) {
        return ResponseEntity.ok(conseilService.findByRegion(region));
    }
}