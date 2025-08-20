package com.cooksy.cooksy.entity.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
@Getter @Setter

public class RecipeCreateRequest {

	private String name;
	
	private String description;
	
	private String construction;	
	
	private String cookingTime;
	
	private String prepationTime;
	
	private int personQuantity;
	
	private int point;
	
	private String category;
	
	private List<String> images;
	
	private String recipeIngredients;
}
