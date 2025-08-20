package com.cooksy.cooksy.entity.dto;

import java.util.List;


import org.springframework.web.multipart.MultipartFile;


import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class RecipeUpdateRequest {

	private String name;
	
	private String description;
	
	private String cookingTime;
	
	private String prepationTime;
	
	private int personQuantity;
	
	private int point;
	private String category;
		
	private List<String> newImages;
	
	private List<String> recipeIngredient;
}
