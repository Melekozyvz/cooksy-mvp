package com.cooksy.cooksy.security;

import java.util.Arrays;
import java.util.Date;
import java.util.function.Function;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.cooksy.cooksy.core.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;


@Component
public class JwtTokenUtil {

	public String getUserNameFromToken(String token) {
		return getClaimFromToken(token,Claims::getSubject);
	}
	
	public Date getExpirationDateFromToken(String token) {
		return getClaimFromToken(token,Claims::getExpiration);
	}
	public <T> T getClaimFromToken(String token,Function<Claims, T> claimsResolver) {
		final Claims claims=getAllClaimsFromToken(token);
		return claimsResolver.apply(claims);
	}

	public Claims getAllClaimsFromToken(String token) {

		return Jwts.parser().setSigningKey(SecurityConstants.SECRET).parseClaimsJws(token).getBody();
	}
	public String doGenerateToken(String subject) {
		Claims claims=Jwts.claims().setSubject(subject);
		claims.put("scopes", Arrays.asList(new SimpleGrantedAuthority("USER")));

		return Jwts.builder().setClaims(claims)
				.setIssuer("nutrition")
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis()+SecurityConstants.EXPIRATION_TIME))
				.signWith(io.jsonwebtoken.SignatureAlgorithm.HS256, SecurityConstants.SECRET).compact();
		
		
	}
	public boolean validateToken(String token,UserDetails userDetails) {
		final String userName=getUserNameFromToken(token);
		return(userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}
	public String generateToken(User user) {
		return this.doGenerateToken(user.getEmail());
	}
	public boolean isTokenExpired(String token) {
		final Date expiration=getExpirationDateFromToken(token);
		return expiration.before(new Date());
	}
}
