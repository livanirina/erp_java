package com.ecole.gestion.config;

import com.ecole.gestion.entity.RoleType;
import com.ecole.gestion.entity.Utilisateur;
import com.ecole.gestion.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Crée le compte responsable par défaut s'il n'existe pas
        if (!utilisateurRepository.existsByUsername("admin")) {
            Utilisateur admin = new Utilisateur();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@ecole.ma");
            admin.setNom("Administrateur");
            admin.setPrenom("Système");
            admin.setRole(RoleType.ROLE_RESPONSABLE);
            admin.setEnabled(true);
            utilisateurRepository.save(admin);
            System.out.println("✅ Compte par défaut créé → admin / admin123 (RESPONSABLE)");
        }
    }
}
