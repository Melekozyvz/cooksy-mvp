package com.cooksy.cooksy.dataaccess;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cooksy.cooksy.core.entity.User;

public interface UserDao extends JpaRepository<User, Long> {

	User getByEmail(String email);
	
	User getByUserName(String userName);
	
	boolean existsByEmail(String email);
	
	User findById(long id);
	
	User findByIdAndIsDeletedFalse(long id);
	
	Optional<User> findByEmailAndIsDeletedFalse(String email);
	
	boolean existsByEmailAndIsDeletedFalse(String email);
	
	List<User> findAllByIsDeletedFalse();
}
