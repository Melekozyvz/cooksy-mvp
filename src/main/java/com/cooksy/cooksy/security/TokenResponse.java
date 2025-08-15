package com.cooksy.cooksy.security;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@JsonAutoDetect(fieldVisibility = Visibility.ANY)
@NoArgsConstructor
@AllArgsConstructor
public class TokenResponse{
		
	private String firstName;
	private String lastName;
	private String userName;
	private String email;
	private String token;
		

}

