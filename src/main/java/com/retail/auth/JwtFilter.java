package com.retail.auth;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.retail.auth.service.CustomUserDetailService;
import com.retail.auth.utility.JWTUtils;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	JWTUtils jwtUtils;
	
	@Autowired 
	CustomUserDetailService userDetailService;
	
	/**
	 * method to validate user and define securityContext for each request
	 */
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException{
		
			final String authHeader = request.getHeader("Authorization");
			String jwt = null;
			String userName = null;
			if(authHeader != null && authHeader.startsWith("Bearer")) {
				jwt = authHeader.substring(7);
				userName = jwtUtils.extractUserName(jwt);
			}
			
			
			//current request is not already authenticated
			if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
				
				UserDetails user = userDetailService.loadUserByUsername(userName);
				if(jwtUtils.validateToken(userName, user,jwt)) {
					UsernamePasswordAuthenticationToken authToken =
	                        new UsernamePasswordAuthenticationToken(
	                                user,
	                                null,
	                                user.getAuthorities()
	                        );

	                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContextHolder.getContext().setAuthentication(authToken);// it tell the spring security that this user is authenticated and setting security context filter
				}
			}
			
			
			filterChain.doFilter(request, response);// pass the request and response to the next filter in the chain
	}
	
	
}
