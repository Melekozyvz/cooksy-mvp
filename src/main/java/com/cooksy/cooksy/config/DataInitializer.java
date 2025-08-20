package com.cooksy.cooksy.config;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.cooksy.cooksy.core.entity.Role;
import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.dataaccess.RoleDao;
import com.cooksy.cooksy.dataaccess.UserDao;

import jakarta.transaction.Transactional;


@Component
public class DataInitializer implements CommandLineRunner {

	@Autowired
	private UserDao userDao;
	
	@Autowired
	private RoleDao roleDao;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public DataInitializer(UserDao userDao,RoleDao roleDao,PasswordEncoder passwordEncoder) {
		this.userDao=userDao;
		this.roleDao=roleDao;
		this.passwordEncoder=passwordEncoder;
	}
	@Transactional
	@Override
	public void run(String... args) throws Exception {
		
		if (roleDao.count()==0) {
			Role adminRole=new Role("ROLE_ADMIN");
			Role userRole=new Role("ROLE_USER");
			
			roleDao.saveAll(List.of(userRole,adminRole));
			
		}


		if (userDao.count()==0) {
			Role adminRole=roleDao.findByRoleName("ROLE_ADMIN");
			
			User admin=new User();
			admin.setEmail("admin@cooksy.com");
			admin.setPassword(passwordEncoder.encode("Cooksy.2296"));
			admin.setUserName("admin");
			admin.setFirstName("yonetici");
			admin.setLastName("admin");
			admin.setCreatedAt(LocalDateTime.now());
			admin.setRole(adminRole);
			userDao.save(admin);
		}
	}

}
