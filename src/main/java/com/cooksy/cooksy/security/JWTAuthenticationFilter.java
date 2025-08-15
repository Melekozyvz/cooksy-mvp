package com.cooksy.cooksy.security;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import com.cooksy.cooksy.security.iml.UserDetailServiceImp;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;

@Service
public class JWTAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private UserDetailServiceImp userDetailServiceImp;
	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String header=request.getHeader(SecurityConstants.HEADER_STRING);
		String userName=null;
		String authToken=null;
		
		if (header!=null&& header.startsWith(SecurityConstants.TOKEN_PREFIX)) {
			authToken=header.replace(SecurityConstants.TOKEN_PREFIX, "");
			try {
				userName=jwtTokenUtil.getUserNameFromToken(authToken);
			} catch (IllegalArgumentException e) {
				throw new RuntimeException(e);
			}catch(ExpiredJwtException e) {
				throw new RuntimeException(e);
			}catch (SignatureException e) {
				throw new RuntimeException(e);
			}
		}
		if (userName!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			UserDetails userDetails=userDetailServiceImp.loadUserByUsername(userName);
			if (jwtTokenUtil.validateToken(authToken, userDetails)) {
				UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authentication);
			}
			
		}
		filterChain.doFilter(request, response);
	}

}
