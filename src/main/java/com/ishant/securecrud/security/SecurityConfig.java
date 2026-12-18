package com.ishant.securecrud.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // public pages
                .requestMatchers("/login", "/register", "/css/**", "/h2-console/**").permitAll()
                // only ADMIN can delete
                .requestMatchers("/employees/delete/**").hasRole("ADMIN")
                // every other route (all CRUD pages) needs a logged-in user
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")                       // custom Thymeleaf login.html
                .defaultSuccessUrl("/employees", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            .exceptionHandling(ex -> ex.accessDeniedPage("/access-denied"));

        // allow the H2 console (dev only) to work inside its frames
        http.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"));
        http.headers(h -> h.frameOptions(f -> f.sameOrigin()));

        return http.build();
    }
}
