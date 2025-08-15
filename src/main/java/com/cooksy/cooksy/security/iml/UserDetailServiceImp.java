package com.cooksy.cooksy.security.iml;

import java.util.Arrays;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.dataaccess.UserDao;


@Service
public class UserDetailServiceImp implements UserDetailsService {

	private UserDao userDao;
	public UserDetailServiceImp(UserDao userDao) {
		this.userDao=userDao;
	}
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		User user=userDao.getByEmail(email);
		if (user==null) {
			throw new UsernameNotFoundException(email);
		}

		return new org.springframework.security.core.userdetails.User(user.getEmail(),user.getPassword(),Arrays.asList(new SimpleGrantedAuthority(user.getRole().getRoleName())));
	}

}
