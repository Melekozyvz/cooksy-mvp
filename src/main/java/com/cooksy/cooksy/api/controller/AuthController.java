package com.cooksy.cooksy.api.controller;

import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cooksy.cooksy.business.abstracts.AuthService;
import com.cooksy.cooksy.business.abstracts.PasswordResetService;
import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.entity.auth.Login;
import com.cooksy.cooksy.entity.auth.ResetPasswordRequest;
import com.cooksy.cooksy.security.TokenResponse;

@RestController
@RequestMapping("/api/auth/")
public class AuthController {

	private AuthService authService;
	private PasswordResetService passwordResetService; 
	
	@Autowired
	public AuthController(AuthService authService,PasswordResetService passwordResetService) {
		this.authService=authService;
		this.passwordResetService=passwordResetService;
	}
	
	@PostMapping("register")
	public ResponseEntity<Result> register(@Valid @RequestBody User user) {
		Result result = this.authService.register(user);
		
		return ResponseEntity.ok(result);
	}

	@PostMapping("login")
	public ResponseEntity<DataResult<TokenResponse>> login(@Valid @RequestBody Login login) {
		DataResult<TokenResponse> result = this.authService.login(login.getEmail(), login.getPassword());
		
		return ResponseEntity.ok(result);
	}
	
	@PostMapping("forgot-password")
	public ResponseEntity<Result> forgotPassword(@RequestBody Map<String, String> request){
		String email=request.get("email");
		Result result=passwordResetService.sendResetPasswordToken(email);
		return ResponseEntity.ok(result);
	}
	
	@PostMapping("reset-password")
	public ResponseEntity<Result> resetPassword(@RequestBody ResetPasswordRequest request){
		Result result=passwordResetService.resetPassword(request.getToken(), request.getNewPassword());
		
		return ResponseEntity.ok(result);
		
	}


}
