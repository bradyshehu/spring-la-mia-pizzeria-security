package org.lessons.java.spring_la_mia_pizzeria_crud.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired 
    private DBUserDetailService userDetailsService;
    
    @Bean
    public PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean 
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http
        .authorizeHttpRequests(
            auth -> auth
            // ADMIN ONLY
            .requestMatchers("/pizzas/create", "/pizzas/edit/**", "/pizzas/*/offers").hasAuthority("ADMIN")
            .requestMatchers("/offers/**").hasAuthority("ADMIN")
            .requestMatchers(HttpMethod.POST, "/pizzas/**").hasAuthority("ADMIN")
            // USER AND ADMIN
            .requestMatchers("/ingredients").hasAnyAuthority("USER", "ADMIN")
            .requestMatchers("/ingredients/**").hasAuthority("ADMIN")
            .requestMatchers("/pizzas", "/pizzas/**").hasAnyAuthority("USER", "ADMIN")
            .anyRequest().authenticated()            )
            .formLogin(
            form -> form
            // .loginPage("/login")          
            .defaultSuccessUrl("/pizzas", true) 
            .permitAll()
            )
            .logout(logout -> logout
            .logoutUrl("/logout")                   
            .logoutSuccessUrl("/login")      
            .invalidateHttpSession(true)            
            .clearAuthentication(true)        
            .permitAll()      
            );

            return http.build();
    }

    @Bean
    @SuppressWarnings("deprecation")
    public DaoAuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
}


