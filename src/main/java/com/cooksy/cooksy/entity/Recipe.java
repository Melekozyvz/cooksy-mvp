package com.cooksy.cooksy.entity;


import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "recipe")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class Recipe {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;
	
	@Column(name = "recipe_images")
	private List<String> recipeImages;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "description")
	private String description;
	
	@Lob
	@Column(name = "construction",columnDefinition = "TEXT")
	private String construction;	
	
	@Column(name = "cooking_time")
	private String cookingTime;
	
	@Column(name = "prepation_time")
	private String prepationTime;
	
	@Column(name = "person_quantity")
	private int personQuantity;
	
	@Column(name = "point")
	private int point;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@Column(name = "modified_at")
	private LocalDateTime modifiedAt;
	
	@Column(name = "deleted_at")
	private LocalDateTime deletedAt;
	
	@Column(name = "category")
	private String category;
	
	@Lob
	@Column(name = "recipe_ingredients",columnDefinition = "TEXT")
	private String recipeIngredients;
}
