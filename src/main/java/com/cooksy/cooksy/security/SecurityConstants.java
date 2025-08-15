package com.cooksy.cooksy.security;

public class SecurityConstants {

	public static final String REGISTER_URL="/api/auth/register";
	public static final String SECRET="nutrition";
	public static final long EXPIRATION_TIME=24*60*60*1000; //1 day
	public static final String TOKEN_PREFIX="Bearer";
	public static final String HEADER_STRING="Authorization";
}
