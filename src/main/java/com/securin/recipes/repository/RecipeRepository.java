package com.securin.recipes.repository;
import com.securin.recipes.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe,Integer> {
 List<Recipe> findAllByOrderByRatingDesc(Pageable pageable);
}





