package com.cooksy.cooksy.dataaccess;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cooksy.cooksy.core.entity.Role;

public interface RoleDao extends JpaRepository<Role, Long>{

	Role findByRoleName(String roleName);
}
