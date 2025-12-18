package com.jobportal.jobPortalBE.config;

import com.jobportal.jobPortalBE.service.JwtService;
import com.jobportal.jobPortalBE.service.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Slf4j
@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    JwtService jwtService;

    @Autowired
    ApplicationContext context;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
    {
        //its start for filter execution
       log.info("here is  JWTFilter is trigger for URL:{}",request.getRequestURI());
        //System.out.println("inside dofilterinternal : jwtfilter");

        String path = request.getRequestURI();


        String authHeader =request.getHeader("Authorization");
        String token = null;
        String email = null;

        if(authHeader!=null && authHeader.startsWith("Bearer ")){
            token = authHeader.substring(7);

            //logging is added
            log.info("extrated token:{}",token);
            email = jwtService.extractEmail(token);

// it  extrating  token & email
            try {
                email = jwtService.extractEmail(token);
                log.info("📧 Extracted Email from Token: {}", email);
            } catch (Exception e) {

                //if token is invalid error is loged
                log.error("Error extracting email: {}", e.getMessage());
            }
        }



        if(email !=null && SecurityContextHolder.getContext().getAuthentication()==null)
        {
            UserDetails userDetails = context.getBean(MyUserDetailsService.class).loadUserByUsername(email);

            //it will load user detail
            log.info("Loaded  user Details:{}",userDetails.getUsername());

            //authentication for usertype will traverse through this
            if(jwtService.validateToken(token, userDetails))
            {
                // gives valaditon sucessfully
                log.info("token validation successfully for:{}",email);

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null,userDetails.getAuthorities());
                       authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                       SecurityContextHolder.getContext().setAuthentication(authToken);
            }
            else
            {
                //it gives validation failed
            log.error("token validation  failed for:{}",email);
            }

        }
        filterChain.doFilter(request,response);
    }
}
