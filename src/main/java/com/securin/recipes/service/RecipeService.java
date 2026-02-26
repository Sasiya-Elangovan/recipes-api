package com.securin.recipes.service;



import com.securin.recipes.model.Recipe;
import com.securin.recipes.repository.RecipeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    // POST API
    public Recipe createRecipe(Recipe recipe) {

        recipe.setTotalTime(
                recipe.getPrepTime() + recipe.getCookTime()
        );

        return recipeRepository.save(recipe);
    }

    // GET TOP RECIPES
    public List<Recipe> getTopRecipes(int limit) {

        Pageable pageable = PageRequest.of(0, limit);

        return recipeRepository.findAllByOrderByRatingDesc(pageable);
    }
}