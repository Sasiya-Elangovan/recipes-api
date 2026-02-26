package com.securin.recipes.dto;

import com.securin.recipes.model.Recipe;

import java.util.List;

public class RecipeResponse {
    private List<Recipe> data;
    public RecipeResponse(List<Recipe> data)
    {
        this.data=data;
    }
    public List<Recipe> getData()
    {
        return data;
    }
    public void setData(List<Recipe> data)
    {
        this.data=data;
    }

}





