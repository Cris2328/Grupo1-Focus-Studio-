package com.focusstudio.config;

import com.focusstudio.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {
    @Bean
    PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(
            UsuarioRepository usuarios,
            PasswordEncoder encoder,
            @Value("${focus.admin.user}") String adminUser,
            @Value("${focus.admin.password}") String adminPassword) {
        return correo -> {
            if (correo.equalsIgnoreCase(adminUser)) {
                if (adminPassword == null || adminPassword.isBlank()) {
                    throw new UsernameNotFoundException("El administrador no tiene contraseña configurada.");
                }
                return User.withUsername(adminUser)
                        .password(encoder.encode(adminPassword))
                        .roles("ADMIN")
                        .build();
            }
            var usuario = usuarios.findByCorreoIgnoreCase(correo)
                    .filter(u -> u.isActivo())
                    .orElseThrow(() -> new UsernameNotFoundException("Cuenta no encontrada o inactiva."));
            return User.withUsername(usuario.getCorreo())
                    .password(usuario.getPasswordHash())
                    .roles("CLIENTE")
                    .build();
        };
    }

    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(a -> a
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/mi-cuenta/**").hasRole("CLIENTE")
                        .anyRequest().permitAll())
                .formLogin(f -> f
                        .loginPage("/login")
                        .defaultSuccessUrl("/", false)
                        .permitAll())
                .logout(l -> l.logoutSuccessUrl("/"))
                .build();
    }
}
