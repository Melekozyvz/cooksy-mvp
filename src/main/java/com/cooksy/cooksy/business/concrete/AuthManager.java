package com.cooksy.cooksy.business.concrete;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.cooksy.cooksy.business.abstracts.AuthService;
import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.core.messages.Messages;
import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.ErrorDataResult;
import com.cooksy.cooksy.core.results.ErrorResult;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.core.results.SuccessDataResult;
import com.cooksy.cooksy.core.results.SuccessResult;
import com.cooksy.cooksy.dataaccess.UserDao;
import com.cooksy.cooksy.security.JwtTokenUtil;
import com.cooksy.cooksy.security.TokenResponse;

@Service
public class AuthManager implements AuthService {

	private UserDao userDao;
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	private AuthenticationManager authenticationManager;
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	public AuthManager(UserDao userDao,BCryptPasswordEncoder bCryptPasswordEncoder,AuthenticationManager authenticationManager,JwtTokenUtil jwtTokenUtil) {
		this.userDao=userDao;
		this.bCryptPasswordEncoder=bCryptPasswordEncoder;
		this.authenticationManager=authenticationManager;
		this.jwtTokenUtil=jwtTokenUtil;
	}
	@Override
	public Result register(User user) {
		//Optional<User> userOpt=Optional.of(this.userDao.getByEmail(user.getEmail()));
		User userOpt=this.userDao.getByEmail(user.getEmail());
		if (userOpt!=null) {
			
			if (userOpt.isDeleted()) {
				//send Reactivate email

				return new SuccessResult(Messages.sendedReactiveEmail);
			
			}else return new ErrorResult(Messages.userAlreadyExists);

		}
			user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
			user.setCreatedAt(LocalDateTime.now());

			User savedUser=userDao.save(user);
			
			if (savedUser==null) {
				return new ErrorResult(Messages.entityCouldntAdd);
			}
			return new SuccessResult(Messages.entityAdded);
		
		
	}

	@Override
	public DataResult<TokenResponse> login(String email, String password) {
		User user=userDao.findByEmailAndIsDeletedFalse(email).orElseThrow(() -> new UsernameNotFoundException(Messages.userNotFound));
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

		} catch (BadCredentialsException e) {
			return new ErrorDataResult<TokenResponse>(Messages.userInvalidUserNameOrPassword);
		}
		final String token=jwtTokenUtil.generateToken(user);
		return new SuccessDataResult<TokenResponse>(new TokenResponse(user.getFirstName(),user.getLastName(),user.getUserName(),email,token),Messages.loginSuccess);
	}
	
	

}
