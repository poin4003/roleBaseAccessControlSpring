package com.test_mybastis_plus.ooo.config;

import org.springframework.security.config.Customizer;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;

import com.test_mybastis_plus.ooo.repository.CustomPersistentTokenRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class MyConfigSecurity {
    private final UserDetailsService userDetailService;
    private final DataSource dataSource;

    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorizeRequest -> authorizeRequest
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            ) 
            .formLogin(form -> form
                .defaultSuccessUrl("/user/info", true)
            )
            .logout(Customizer.withDefaults())
            .rememberMe(remember -> remember
                .tokenValiditySeconds(2 * 24 * 60 * 60)
                .tokenRepository(persistentRememberMeToken())
                .key("keyScretKey")
                .userDetailsService(userDetailService));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public PersistentTokenRepository persistentRememberMeToken() {
        CustomPersistentTokenRepository rememberMeToken = new CustomPersistentTokenRepository(); 
        rememberMeToken.setDataSource(dataSource);

        return rememberMeToken;
    }
}
