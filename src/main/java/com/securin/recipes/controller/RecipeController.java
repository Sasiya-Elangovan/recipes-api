package com.securin.recipes.controller;


import com.securin.recipes.dto.RecipeResponse;
import com.securin.recipes.model.Recipe;
import com.securin.recipes.service.RecipeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

     //JSON → Recipe object   @RequestBody = parsing JSON into Java object.
    @PostMapping
    public ResponseEntity<Recipe> createRecipe(
            @RequestBody Recipe recipe) {

        if (recipe.getTitle() == null ||
                recipe.getCuisine() == null ||
                recipe.getPrepTime() == null ||
                recipe.getCookTime() == null) {

            return ResponseEntity.badRequest().build();
        }

        Recipe savedRecipe =
                recipeService.createRecipe(recipe);

        return new ResponseEntity<>(
                savedRecipe,
                HttpStatus.CREATED
        );
    }

    @GetMapping("/top")
    public ResponseEntity<RecipeResponse> getTopRecipes(
            @RequestParam(defaultValue = "5") int limit){
        if(limit <= 0)
        {
            return ResponseEntity.badRequest().build();
        }
        List<Recipe> recipes=recipeService.getTopRecipes(limit);
        RecipeResponse response=new RecipeResponse(recipes);
        return ResponseEntity.ok(response);

    }

}
