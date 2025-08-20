package com.cooksy.cooksy.business.abstracts;

import com.cooksy.cooksy.core.results.Result;

public interface PasswordResetService {

	Result resetPassword(String token,String newPassword);
	
	Result sendResetPasswordToken(String email);
	
}
