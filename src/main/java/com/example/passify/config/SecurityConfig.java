package com.example.passify.config;

import com.example.passify.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/api/auth/**").permitAll()
                                .requestMatchers("/swagger-ui/**").permitAll()
                                .requestMatchers("/v3/api-docs/**").permitAll()
                                .requestMatchers("/swagger-ui.html").permitAll()
                                .requestMatchers("/h2-console/**").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/countries/**").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/travel-alerts/**").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/airlines/**").permitAll()

                                .requestMatchers(HttpMethod.POST, "/api/countries/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/countries/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/countries/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/travel-alerts/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/travel-alerts/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/travel-alerts/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/tags/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/tags/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/tags/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/airlines/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/airlines/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/airlines/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/visa-requirements/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/visa-requirements/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/visa-requirements/**").hasRole("ADMIN")
                                .requestMatchers("/api/users/**").hasRole("ADMIN")

                                .requestMatchers("/api/users/*/passports/**").authenticated()
                                .requestMatchers("/api/users/*/profile/**").authenticated()
                                .requestMatchers("/api/users/*/wishlist/**").authenticated()
                                .requestMatchers(HttpMethod.GET, "/api/reviews/**").permitAll()
                                .requestMatchers("/api/reviews/**").authenticated()
                                .requestMatchers("/api/visa-applications/**").authenticated()
                                .requestMatchers(HttpMethod.GET, "/api/visa-requirements/**").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/tags/**").permitAll()
                                .requestMatchers("/api/trips/**").authenticated()
                                .requestMatchers("/api/activity-logs/**").hasRole("ADMIN")

                                .anyRequest().authenticated()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(AbstractHttpConfigurer::disable)
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable));

        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}