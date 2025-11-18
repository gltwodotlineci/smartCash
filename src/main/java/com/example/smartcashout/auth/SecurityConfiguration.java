package com.example.smartcashout.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfiguration {

    private final AuthenticationProvider authenticationProvider;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfiguration(JwtAuthenticationFilter jwtAuthenticationFilter, AuthenticationProvider authenticationProvider) {
        this.authenticationProvider = authenticationProvider;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth ->
                    auth
                            .requestMatchers("/", "/api/users/logout", "/api/auth/**").permitAll()
                            .requestMatchers("/api/wallets/create", "/api/wallets/addBalance2Wallet").hasAnyRole("SUPER_ADMIN", "ADMIN")
                            .requestMatchers("/api/users/all").hasAnyRole("SUPER_ADMIN", "ADMIN")
                            .requestMatchers("/api/balances/all").hasAnyRole("SUPER_ADMIN", "ADMIN")
                            .requestMatchers("/api/balances/updateAmount").hasAnyRole("SUPER_ADMIN", "ADMIN")
                            .requestMatchers("/api/cards/create").hasRole("SUPER_ADMIN")
                            .requestMatchers("/api/cards/all").hasRole("SUPER_ADMIN")
                            .anyRequest().authenticated())
                            .sessionManagement(session -> session
                            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
