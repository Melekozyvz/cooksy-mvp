package com.cooksy.cooksy.business.concrete;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;

import jakarta.transaction.Transactional;

import com.cooksy.cooksy.business.abstracts.RecipeService;
import com.cooksy.cooksy.core.messages.Messages;
import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.ErrorResult;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.core.results.SuccessDataResult;
import com.cooksy.cooksy.core.results.SuccessResult;
import com.cooksy.cooksy.dataaccess.RecipeDao;
import com.cooksy.cooksy.entity.Recipe;
import com.cooksy.cooksy.entity.dto.RecipeCreateRequest;
import com.cooksy.cooksy.entity.dto.RecipeUpdateRequest;

@Service
public class RecipeManager implements RecipeService{

	private RecipeDao recipeDao;


	@Autowired
	public RecipeManager(RecipeDao recipeDao) {
		this.recipeDao=recipeDao;
		
	}
	@Override
	public Result addRecipe(RecipeCreateRequest request) {
		Recipe recipe=new Recipe();
		recipe.setName(request.getName());
		recipe.setDescription(request.getDescription());
		recipe.setConstruction(request.getConstruction());
		recipe.setCategory(request.getCategory());
		recipe.setCookingTime(request.getCookingTime());
		recipe.setPersonQuantity(request.getPersonQuantity());
		recipe.setPoint(request.getPoint());
		recipe.setPrepationTime(request.getPrepationTime());
		recipe.setRecipeImages(request.getImages());
		recipe.setRecipeIngredients(request.getRecipeIngredients());
				
		recipe.setCreatedAt(LocalDateTime.now());
		Recipe addedRecipe=this.recipeDao.save(recipe);
		if (addedRecipe==null) return new ErrorResult("Tarif "+Messages.entityCouldntAdd);
		return new SuccessResult("Tarif "+Messages.entityAdded);
	}

	@Override
	public DataResult<List<Recipe>> getAll() {
		return new SuccessDataResult<List<Recipe>>(this.recipeDao.findAll(),Messages.entitiesListed);
	}

	@Override
	public Result update(long id, RecipeUpdateRequest entity) {
		Optional<Recipe> recipeOp=recipeDao.findById(id);
		if (!recipeOp.isPresent()) {
			return new ErrorResult(Messages.recipeNotFound);
		}
		Recipe recipe=recipeOp.get();
		recipe.setName(entity.getName());
		recipe.setDescription(entity.getDescription());
		recipe.setCookingTime(entity.getCookingTime());
		recipe.setPrepationTime(entity.getPrepationTime());
		recipe.setPersonQuantity(entity.getPersonQuantity());
		recipe.setPoint(entity.getPoint());
		recipe.setCategory(entity.getCategory());
		recipe.setRecipeImages(entity.getNewImages());
		recipe.setRecipeIngredients(entity.getRecipeIngredient().toString());
		recipe.setModifiedAt(LocalDateTime.now());
		
		
		return new SuccessResult(Messages.recipeUpdated);
	}

	public Result delete(long id) {
		Recipe recipe=recipeDao.findById(id).get();
		
		recipeDao.delete(recipe);
		
		return new SuccessResult("Tarif "+Messages.entityDeleted);
	}
	@Transactional
	@Override
	public DataResult<Recipe> getRandomRecipe() {
		Recipe recipe=this.recipeDao.findRandomRecipe();
		return new SuccessDataResult<Recipe>(recipe);
	}
	@Transactional
	@Override
	public DataResult<Map<String, Recipe>> getDailyMenu() {

		Map<String, Recipe> menu=new HashMap<String, Recipe>();
		menu.put("soup", recipeDao.findRandomRecipeByCategory("soup"));
		menu.put("main_course", recipeDao.findRandomRecipeByCategory("main_course"));
		menu.put("side_dish", recipeDao.findRandomRecipeByCategory("side_dish"));
		menu.put("desert", recipeDao.findRandomRecipeByCategory("desert"));

		return new SuccessDataResult<Map<String,Recipe>>(menu);
	}
}
