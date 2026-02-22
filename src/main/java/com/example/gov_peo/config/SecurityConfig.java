/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

//import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
//import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
//import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
//import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import org.springframework.beans.factory.annotation.Autowired;

//@Configuration
/**
 *
 * @author pgoqm
 */
@Configuration
public class SecurityConfig {
    
    @Autowired
    private CustomUserDetailsService userDetailsService;
    
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public DaoAuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
//            .authorizeHttpRequests(auth -> auth
//                .anyRequest().permitAll() // Allow all endpoints
//            )
//            .csrf(csrf -> csrf.disable()) // Disable CSRF protection (for dev)
//            .formLogin(form -> form.disable()) // Disable login form
//            .httpBasic(basic -> basic.disable()); // Disable HTTP Basic
                
            .authorizeHttpRequests(auth -> auth
<<<<<<< Updated upstream
                .requestMatchers("/users/add").hasRole("Admin")
                .requestMatchers("/users/edit/**").hasRole("Admin")
                .requestMatchers("/users/remove/**").hasRole("Admin")
                .requestMatchers("/users/view/**").hasAnyRole("Admin", "Viewer")
//                .requestMatchers("/projects/**").hasAnyRole("Admin", "Engineer")
                .requestMatchers("/contractors/add").hasAnyRole("Admin", "Engineer")
=======
//                .requestMatchers("/users/add").hasRole("Admin")
>>>>>>> Stashed changes
                .requestMatchers("/login","/css/**","/js/**", "/images/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/dashboard",true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
//                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
//                .permitAll()
            )
            .exceptionHandling(ex -> ex
                .accessDeniedHandler(accessDeniedHandler())
            )
            .sessionManagement(session -> session
                .maximumSessions(1)
                .expiredUrl("/login?expired")
            );
        
//        http.formLogin(form -> form
//            .loginPage("/login")
//            .successHandler((request, response, authentication) ->{
//                response.sendRedirect("/dashboard");
//            })
//        )
//        .exceptionHandling(ex -> ex
//            .accessDeniedHandler((request, response, accessDeniedException) -> {
//                response.sendRedirect("/dashboard");
//            })
//        );
//        
        return http.build();
    }
    
    @Bean
    public AccessDeniedHandler accessDeniedHandler(){
        return (request, response, accessDeniedException) -> {
            response.sendRedirect("/users");
        };
    }
    
}
