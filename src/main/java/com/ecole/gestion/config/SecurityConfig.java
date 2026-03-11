package com.ecole.gestion.config;

import com.ecole.gestion.security.CustomUserDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.io.IOException;
import java.util.Collection;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // Redirige vers la bonne page après login selon le rôle
    @Bean
    public AuthenticationSuccessHandler successHandler() {
        return new AuthenticationSuccessHandler() {
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request,
                                                HttpServletResponse response,
                                                Authentication authentication) throws IOException {
                Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
                String redirectUrl = "/";
                for (GrantedAuthority authority : authorities) {
                    if (authority.getAuthority().equals("ROLE_ETUDIANT")) {
                        redirectUrl = "/notes/mes-notes";
                        break;
                    }
                }
                response.sendRedirect(request.getContextPath() + redirectUrl);
            }
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // CSRF désactivé pour JSP classique
            .csrf(csrf -> csrf.disable())

            .authenticationProvider(authProvider())

            .authorizeHttpRequests(auth -> auth
                // Pages publiques
                .requestMatchers(
                    "/auth/login", "/auth/register", "/auth/acces-refuse",
                    "/css/**", "/js/**", "/images/**", "/webjars/**", "/error"
                ).permitAll()

                // RESPONSABLE uniquement
                .requestMatchers("/utilisateurs/**").hasRole("RESPONSABLE")
                .requestMatchers("/filieres/**").hasRole("RESPONSABLE")
                .requestMatchers("/historique/**").hasRole("RESPONSABLE")
                .requestMatchers("/notes/valider/**").hasRole("RESPONSABLE")
                .requestMatchers("/notes/annuler/**").hasRole("RESPONSABLE")

                // RESPONSABLE + ENSEIGNANT
                .requestMatchers("/etudiants/**").hasAnyRole("RESPONSABLE", "ENSEIGNANT")
                .requestMatchers("/matieres/**").hasAnyRole("RESPONSABLE", "ENSEIGNANT")
                .requestMatchers("/notes/nouveau").hasAnyRole("RESPONSABLE", "ENSEIGNANT")
                .requestMatchers("/notes/modifier/**").hasAnyRole("RESPONSABLE", "ENSEIGNANT")
                .requestMatchers("/notes/supprimer/**").hasAnyRole("RESPONSABLE", "ENSEIGNANT")

                // Tous les rôles connectés
                .requestMatchers("/", "/notes", "/notes/mes-notes").authenticated()

                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/auth/login")
                .loginProcessingUrl("/auth/login")
                .successHandler(successHandler())
                .failureUrl("/auth/login?error=true")
                .usernameParameter("username")
                .passwordParameter("password")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/auth/logout", "GET"))
                .logoutSuccessUrl("/auth/login?logout=true")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )

            .exceptionHandling(ex -> ex
                .accessDeniedPage("/auth/acces-refuse")
            );

        return http.build();
    }
}
