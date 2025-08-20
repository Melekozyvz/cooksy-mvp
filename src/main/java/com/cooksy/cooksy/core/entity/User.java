package com.cooksy.cooksy.core.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;
	
	@NotNull
	@NotEmpty
	@Column(name = "first_name")
	private String firstName;
	
	@NotNull
	@NotEmpty
	@Column(name = "last_name")
	private String lastName;
	
	@NotNull
	@NotEmpty
	@Column(name = "email",unique = true,nullable = false)
	private String email;
	
	@NotNull
	@NotEmpty
	@Column(name = "user_name",unique = true)
	private String userName;
	
	@NotNull
	@NotEmpty
	@Column(name = "password")
	private String password;

	@Column(name = "is_deleted")
	private boolean isDeleted=false;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "modified_at")
	private LocalDateTime modifiedAt;
	
	@Column(name = "deleted_at")
	private LocalDateTime deletedAt;
	
	@ManyToOne()
	@JoinColumn(name = "role_id")
	private Role role;
	
}
