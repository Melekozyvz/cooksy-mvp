package com.cooksy.cooksy.dataaccess;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cooksy.cooksy.entity.Recipe;

public interface RecipeDao extends JpaRepository<Recipe, Long>{

	@Query(value = "SELECT * FROM recipe WHERE category=:category ORDER BY RANDOM() LIMIT 1",nativeQuery = true )
	Recipe findRandomRecipeByCategory(@Param("category") String category);
	
	@Query(value = "SELECT * FROM recipe ORDER BY RANDOM() LIMIT 1",nativeQuery = true )
	Recipe findRandomRecipe();
}
