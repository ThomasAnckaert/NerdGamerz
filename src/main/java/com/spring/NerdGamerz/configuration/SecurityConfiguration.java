package com.spring.NerdGamerz.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    private static final String LOGIN_PAGE = "/login";
    private static final String[] AUTHORIZED_ANYBODY = new String[]{"/", "/login", "/register", "/home", "/description", "/cart/**", "/products/**", "/products/add/**", "/company"};
    private static final String[] AUTHORIZED_ADMIN = new String[]{"/admin/**"};

    private final CartMergingSuccessHandlerConfiguration successHandler;

    public SecurityConfiguration(CartMergingSuccessHandlerConfiguration successHandler) {
        this.successHandler = successHandler;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(AUTHORIZED_ANYBODY).permitAll()
                        .requestMatchers(AUTHORIZED_ADMIN).hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .successHandler(successHandler)
                        .loginPage(LOGIN_PAGE)
                        .permitAll()
                        .usernameParameter("email")
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    }

    @Bean
    static RoleHierarchy roleHierarchy() {
        return RoleHierarchyImpl.fromHierarchy("ROLE_ADMIN > ROLE_USER");
    }
}