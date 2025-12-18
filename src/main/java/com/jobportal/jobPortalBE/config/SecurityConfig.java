package com.jobportal.jobPortalBE.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//looks clear for now
//here :
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig
{
    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    //called from :
    //calling to : jwt filter
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        //lambda way
        System.out.println("inside filter chain : security config");
        http.csrf(customizer -> customizer.disable()) //disabling csrf
        .authorizeHttpRequests(request -> request
                .requestMatchers("/seeker/register","/seeker/login","/employer/register","/employer/login","/uploads/logos/")
                .permitAll()

                //only seeker can call seeker api
                .requestMatchers("/seeker/**").hasAuthority("seeker")
                //only employer can call employer api
                .requestMatchers("/employer/**").hasAuthority("employer")
                .anyRequest().authenticated())
                .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) //no need to maintain session inside server
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();

    }

    @Autowired
    private UserDetailsService userDetailsService;

    //called from :
    //calling to :userdetails service
    @Bean
    public AuthenticationProvider authProvider(UserDetailsService userDetailsService) {
        System.out.println("inside authentication provider : security config");
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));  // use BCrypt ideally
        System.out.println("provider : "+provider);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
        System.out.println("inside authentication manager : security config");
        System.out.println("authentication manager "+config.getAuthenticationManager());
        return config.getAuthenticationManager();
    }
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder(12);
//    }


}
