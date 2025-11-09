package com.example.EmployeeCurdDemo.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
      httpSecurity
              .csrf(csrf -> csrf.disable())
              .authorizeHttpRequests(auth ->auth
                      .requestMatchers("/actuator/**","/h2-console/**").permitAll()
                       .anyRequest().authenticated()
                )
                       .httpBasic(Customizer.withDefaults());
        // allow H2 console frames if used
        httpSecurity.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return httpSecurity.build();
    }

    @Bean
    public UserDetailsService users() {
        UserDetails user = User.withDefaultPasswordEncoder() // for demo only
                .username("Viswa")
                .password("@Viswa123")
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(user);
    }
}
