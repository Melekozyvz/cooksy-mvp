package com.cooksy.cooksy.dataaccess;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cooksy.cooksy.entity.auth.PasswordResetToken;

public interface PasswordResetTokenDao extends JpaRepository<PasswordResetToken	, Long>{

	PasswordResetToken findByToken(String token);
}
