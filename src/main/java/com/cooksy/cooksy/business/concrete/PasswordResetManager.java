package com.cooksy.cooksy.business.concrete;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cooksy.cooksy.business.abstracts.PasswordResetService;
import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.core.messages.Messages;
import com.cooksy.cooksy.core.results.ErrorResult;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.core.results.SuccessResult;
import com.cooksy.cooksy.dataaccess.PasswordResetTokenDao;
import com.cooksy.cooksy.dataaccess.UserDao;
import com.cooksy.cooksy.entity.auth.PasswordResetToken;

@Service
public class PasswordResetManager implements PasswordResetService {

	private UserDao userDao;
	private PasswordResetTokenDao passwordResetTokenDao;
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	public PasswordResetManager(UserDao userDao,PasswordResetTokenDao passwordResetTokenDao,BCryptPasswordEncoder bCryptPasswordEncoder) {
		this.userDao=userDao;
		this.passwordResetTokenDao=passwordResetTokenDao;
		this.bCryptPasswordEncoder=bCryptPasswordEncoder;
	}
	@Override
	public Result resetPassword(String token, String newPassword) {

		PasswordResetToken resetToken=passwordResetTokenDao.findByToken(token);
		if (resetToken==null) 
			return new ErrorResult(Messages.invalidToken);
		if (resetToken.isUsed()|| resetToken.getExpiryDate().isBefore(LocalDateTime.now())) 
			return new ErrorResult(Messages.tokenExpireOrUsed);
		User user=resetToken.getUser();
		user.setPassword(bCryptPasswordEncoder.encode(newPassword));
		user.setModifiedAt(LocalDateTime.now());
		userDao.save(user);
		
		resetToken.setUsed(true);
		passwordResetTokenDao.save(resetToken);
		return new SuccessResult(Messages.passwordChangedSuccess);
	}

	@Override
	public Result sendResetPasswordToken(String email) {
		User user=userDao.findByEmailAndIsDeletedFalse(email).orElseThrow(() -> new UsernameNotFoundException(Messages.userNotFound));
		if (user==null) {
			return new ErrorResult(Messages.userNotFound);
		}
		String token=UUID.randomUUID().toString();
		
		PasswordResetToken resetToken=new PasswordResetToken();
		resetToken.setUser(user);
		resetToken.setToken(token);
		resetToken.setExpiryDate(LocalDateTime.now().plusHours(1));
		
		//Mail gönderme işlemi
		System.out.println("Reset link: https://uygulama.com/reset-password?token"+token);
		return new SuccessResult(Messages.passwordResetMailSended);
	}

}
