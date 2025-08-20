package com.cooksy.cooksy.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cooksy.cooksy.business.abstracts.RecipeService;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.entity.dto.RecipeCreateRequest;
import com.cooksy.cooksy.entity.dto.RecipeUpdateRequest;

@RestController
@RequestMapping("/api/recipe/")
public class RecipeController {
	
	private RecipeService recipeService;

	@Autowired
	public RecipeController(RecipeService recipeService) {
		this.recipeService=recipeService;
	}
	@PostMapping("recipes")
	public ResponseEntity<Result> addRecipe(@RequestBody RecipeCreateRequest recipeCreateRequest){
		return ResponseEntity.ok(recipeService.addRecipe(recipeCreateRequest));
	}
	@PutMapping("{id}")
	public ResponseEntity<Result> updateRecipe(@PathVariable long id,@ModelAttribute RecipeUpdateRequest request){
		Result result=recipeService.update(id, request);
		return ResponseEntity.ok(result);
	}
	@GetMapping("getall")
	public ResponseEntity<Result> getAll() {	
		
		return ResponseEntity.ok(this.recipeService.getAll());
	}
	@GetMapping("dailymenu")
	public ResponseEntity<Result> getDailyMenu() {	
		return ResponseEntity.ok(this.recipeService.getDailyMenu());
	}
	@GetMapping("random_recipe")
	public ResponseEntity<Result> getRandomRecipe() {	
		return ResponseEntity.ok(this.recipeService.getRandomRecipe());
	}
}
