package com.cooksy.cooksy.business.concrete;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cooksy.cooksy.business.abstracts.EntityService;
import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.core.messages.Messages;
import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.ErrorResult;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.core.results.SuccessDataResult;
import com.cooksy.cooksy.core.results.SuccessResult;
import com.cooksy.cooksy.dataaccess.UserDao;

@Service
public class UserManager implements EntityService<User> {

	private UserDao userDao;
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	public UserManager(UserDao userDao,BCryptPasswordEncoder bCryptPasswordEncoder) {
		this.userDao = userDao;
		this.bCryptPasswordEncoder=bCryptPasswordEncoder;
	}

	@Override
	public Result add(User entity) {
		entity.setCreatedAt(LocalDateTime.now());
		User addedUser=this.userDao.save(entity);
		if(addedUser==null) return new ErrorResult("User "+Messages.entityAdded);
		return new SuccessResult("User "+Messages.entityAdded);
	}

	@Override
	public DataResult<List<User>> getAll() {
		return new SuccessDataResult<List<User>>(this.userDao.findAll(),"Users "+Messages.entitiesListed);
	}

	@Override
	public Result update(long id,User entity) {
		User user=userDao.findByIdAndIsDeletedFalse(id);
		user.setFirstName(entity.getFirstName());
		user.setLastName(entity.getLastName());
		user.setUserName(entity.getUserName());
		user.setEmail(entity.getEmail());
		user.setPassword(entity.getPassword());
		user.setRole(entity.getRole());
		user.setModifiedAt(LocalDateTime.now());
		User savedUser =this.userDao.save(user);
		if (savedUser==null) return new ErrorResult(Messages.entityCoulntUpdated);
		return new SuccessResult(Messages.entityUpdated);
	}
	public Result updatePassword(long id,String oldPassword,String newPassword) {
		User user=this.userDao.findByIdAndIsDeletedFalse(id);
		if (user==null) return new ErrorResult(Messages.userNotFound);
		if (!bCryptPasswordEncoder.matches(oldPassword,user.getPassword())) {
			return new ErrorResult(Messages.passwordNotMatch);
		}
		user.setPassword(bCryptPasswordEncoder.encode(newPassword));
		user.setModifiedAt(LocalDateTime.now());
		this.userDao.save(user);
		return new SuccessResult("Kullanıcı "+Messages.entityUpdated);
		
	}

	@Override
	public Result delete(long id) {
		
		User user=this.userDao.findByIdAndIsDeletedFalse(id);
		if(user==null) return new ErrorResult(Messages.userNotFound);
		try {
			user.setDeleted(true);
			user.setDeletedAt(LocalDateTime.now());
			this.userDao.save(user);
		} catch (Exception e) {
			return new ErrorResult(Messages.entityCoulntDeleted);
		}
		return new SuccessResult(Messages.entityDeleted);
	}

}
