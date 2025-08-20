package com.cooksy.cooksy.business.abstracts;

import java.util.List;
import java.util.Map;

import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.entity.Recipe;
import com.cooksy.cooksy.entity.dto.RecipeCreateRequest;
import com.cooksy.cooksy.entity.dto.RecipeUpdateRequest;

public interface RecipeService {
	public Result update(long id,RecipeUpdateRequest recipeUpdateRequest);
	public Result addRecipe(RecipeCreateRequest recipeCreateRequest);
	public DataResult<List<Recipe>> getAll();
	public DataResult<Recipe> getRandomRecipe();
	public DataResult<Map<String, Recipe>> getDailyMenu();

}
