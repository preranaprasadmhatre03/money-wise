package com.prerana.expense_tracker.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.prerana.expense_tracker.util.JWTUtil;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtRequestFilter extends OncePerRequestFilter {

	private final UserDetailsService userDetailsService;
	private final JWTUtil jwtUtil;
	
	
//	@Override
//	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//		final String authHeader = request.getHeader("Authorization");
//		String email = null;
//		String jwt = null;
//		
//		if (authHeader != null && authHeader.startsWith("Bearer ")) {
//			jwt = authHeader.substring(7);
//			email = jwtUtil.extractUsername(jwt);
//		}
//		
//		if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//			UserDetails userDetails = this.userDetailsService.loadUserByUsername(email);
//			if(jwtUtil.validateToken(jwt, userDetails)) {
//				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//						userDetails, null, userDetails.getAuthorities()
//						);
//				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//				SecurityContextHolder.getContext().setAuthentication(authToken);
//			}
//		}
//		filterChain.doFilter(request, response);
//		
//	}
	
	
	 @Override
	    protected void doFilterInternal(HttpServletRequest request,
	                                    HttpServletResponse response,
	                                    FilterChain filterChain) throws ServletException, IOException {

	        final String authHeader = request.getHeader("Authorization");

	        if (authHeader != null && authHeader.startsWith("Bearer ")) {
	            String jwt = authHeader.substring(7).trim();

	            // A valid JWT has exactly 2 dots; skip junk like "undefined" or "null"
	            if (jwt.chars().filter(c -> c == '.').count() == 2) {
	                try {
	                    String email = jwtUtil.extractUsername(jwt);

	                    if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
	                        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

	                        if (jwtUtil.validateToken(jwt, userDetails)) {
	                            UsernamePasswordAuthenticationToken authToken =
	                                    new UsernamePasswordAuthenticationToken(
	                                            userDetails, null, userDetails.getAuthorities());
	                            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                            SecurityContextHolder.getContext().setAuthentication(authToken);
	                        }
	                    }
	                } catch (JwtException | IllegalArgumentException | UsernameNotFoundException e) {
	                    // Bad, expired or tampered token: stay unauthenticated.
	                    // Protected endpoints will then be rejected by Spring Security.
	                    logger.debug("JWT authentication skipped: " + e.getMessage());
	                }
	            }
	        }

	        filterChain.doFilter(request, response);
	    }

	    @Override
	    protected boolean shouldNotFilter(HttpServletRequest request) {
	        String path = request.getServletPath();
	        // Adjust to your public endpoints (context path /api/v1.0 is not included here)
	        return path.equals("/login")
	                || path.equals("/register")
	                || path.startsWith("/activate");
	    }
	
	
	
	
}
