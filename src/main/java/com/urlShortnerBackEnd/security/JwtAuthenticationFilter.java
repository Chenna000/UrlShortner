package com.urlShortnerBackEnd.security;

import com.urlShortnerBackEnd.service.UserDetailsImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtils jwtTokenProvider;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        try{
            /*
            1. Get the JWT token from the Authorization header
            2. Validate the token
            3. Extract user details from the token
            4. Set the user details in the SecurityContext
            5. Continue the filter chain

            * */

            String jwt =  jwtTokenProvider.getJwtFromHeader(request);
            if(jwt!=null && jwtTokenProvider.validateToken(jwt)){
                // Extract user details from the token
                // Set the user details in the SecurityContext
                // Continue the filter chain
                // We will implement these steps later
                String username = jwtTokenProvider.getUserNameFromJwtToken(jwt);
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                if(userDetails!=null){
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                    // Set the authentication in the SecurityContext
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    // Set the authentication in the SecurityContext
                    // So that we can access the user details in the controller
                    // And authorize the user to access the requested resource
                    // We will implement this step later
                    SecurityContextHolder .getContext().setAuthentication(authentication);

                }
            }
        } catch (Exception e) {
                e.printStackTrace();
            }
        filterChain.doFilter(request,response);

    }
}
