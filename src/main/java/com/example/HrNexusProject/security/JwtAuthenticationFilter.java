package com.example.HrNexusProject.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public abstract class JwtAuthenticationFilter extends OncePerRequestFilter{
	private final JwtTokenUtil jwtUtil;
	private final CustomUserDetailService customUserDetail;
	
	public JwtAuthenticationFilter(JwtTokenUtil jwtUtil,
			CustomUserDetailService customUserDetail) {
		this.jwtUtil=jwtUtil;
		this.customUserDetail=customUserDetail;
		
	}
	
	@Autowired
	private TokenBlockService tokenBlockService;
	
	public void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)throws RuntimeException, IOException, ServletException {
		
		String header = request.getHeader("Authorization");
		
		String token = null;
		
		String tokenBlock= jwtUtil.extractToken(header);
		
		if(StringUtils.hasText(token) && header.startsWith("Bearer ")) {
			token = header.substring(7);
			
		}
		
		if(token!=null && jwtUtil.validateToken(token)) {
			String userEmail= jwtUtil.gerUserEmail(token);
			

			try {
				UserDetails userDetails = customUserDetail.loadUserByUserEmail(userEmail);
				
				UsernamePasswordAuthenticationToken authentication= 
						new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
				
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authentication);
				
			} catch (Exception e) {
				SecurityContextHolder.clearContext();
				response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "user not found");
				return ;
			}
			
			
			if(tokenBlock != null) {
				
				if(tokenBlockService.iskillingToken(tokenBlock)) {
					response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
					response.getWriter().write("Account loggedOut ");
					
					return;
				}
			}
			
			
			
		}
		
		filterChain.doFilter(request, response);
		
	}
}



//JwtAuthenticationFilter: not abstract, registered as a component
//@Component
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
// private final JwtTokenUtil jwtUtil;
// private final CustomUserDetailService userDetailsService;
// private final TokenBlockService tokenBlockService;
//
// public JwtAuthenticationFilter(JwtTokenUtil jwtUtil,
//         CustomUserDetailService userDetailsService,
//         TokenBlockService tokenBlockService) {
//     this.jwtUtil = jwtUtil;
//     this.userDetailsService = userDetailsService;
//     this.tokenBlockService = tokenBlockService;
// }
//
// @Override
// protected void doFilterInternal(HttpServletRequest request,
//         HttpServletResponse response, FilterChain chain)
//         throws ServletException, IOException {
//
//     String token = jwtUtil.extractToken(request.getHeader("Authorization"));
//
//     if (token != null) {
//         if (tokenBlockService.iskillingToken(token)) {
//             response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Logged out");
//             return;
//         }
//         if (jwtUtil.validateToken(token)
//                 && SecurityContextHolder.getContext().getAuthentication() == null) {
//             try {
//                 UserDetails ud = userDetailsService
//                     .loadUserByUsername(jwtUtil.gerUserEmail(token));
//                 var auth = new UsernamePasswordAuthenticationToken(
//                     ud, null, ud.getAuthorities());
//                 auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                 SecurityContextHolder.getContext().setAuthentication(auth);
//             } catch (Exception e) {
//                 SecurityContextHolder.clearContext();
//                 response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "User not found");
//                 return;
//             }
//         }
//     }
//     chain.doFilter(request, response);
// }
//}
