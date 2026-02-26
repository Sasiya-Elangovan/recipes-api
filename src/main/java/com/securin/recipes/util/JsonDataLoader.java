package com.securin.recipes.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.securin.recipes.model.Recipe;
import com.securin.recipes.repository.RecipeRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class JsonDataLoader {

    private final RecipeRepository recipeRepository;

    public JsonDataLoader(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @PostConstruct
    public void loadJsonData() {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    getClass().getResourceAsStream("/data.json");

            //Converts JSON array → List<Recipe>
            List<Recipe> recipes =
                    mapper.readValue(inputStream,
                            new TypeReference<List<Recipe>>() {});

            for (Recipe recipe : recipes) {
                recipe.setTotalTime(
                        recipe.getPrepTime() + recipe.getCookTime()
                );

                recipe.setNutrients(
                        mapper.writeValueAsString(recipe.getNutrients())
                );
            }

            recipeRepository.saveAll(recipes);

            System.out.println("JSON data loaded successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
