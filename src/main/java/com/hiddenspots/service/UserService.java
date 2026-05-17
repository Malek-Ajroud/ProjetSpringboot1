package com.hiddenspots.service;
import java.util.List;
import com.hiddenspots.model.Role;
import com.hiddenspots.model.User;
import com.hiddenspots.repository.UserRepository;
import com.hiddenspots.repository.ConseilRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final ConseilRepository conseilRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, ConseilRepository conseilRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.conseilRepository = conseilRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // RÈGLE MÉTIER : inscrire(User user) : encoder le mot de passe avec BCrypt avant de sauvegarder
    // RÈGLE MÉTIER : Un utilisateur avec role=LOCAL doit avoir une region non nulle
    public User inscrire(User user) {
        if (user.getRole() == Role.LOCAL && (user.getRegion() == null || user.getRegion().isEmpty())) {
            throw new IllegalStateException("Un local doit avoir une région spécifiée.");
        }
        user.setMotDePasse(passwordEncoder.encode(user.getMotDePasse()));
        return userRepository.save(user);
    }

    // RÈGLE MÉTIER : mettreAJourCertification(Long userId) : après chaque conseil posté, recompter nbConseils et passer certifie=true si nbConseils >= 5
    public void mettreAJourCertification(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User non trouvé"));
        long nbConseils = conseilRepository.countByAuteurId(userId);
        user.setNbConseils((int) nbConseils);
        user.setCertifie(nbConseils >= 5);
        userRepository.save(user);
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }
    public List<User> findLocalsByRegion(String region) {
        return userRepository.findByRoleAndRegion(Role.LOCAL, region);
    }
}
