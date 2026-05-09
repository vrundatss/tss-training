package com.tss.MiniProject.FoodOrderingSystem.model.Category;


public class Category {

    private int categoryId;
    private ItemCategoryType categoryType;

    public Category(int categoryId, ItemCategoryType categoryType) {
        this.categoryId = categoryId;
        this.categoryType = categoryType;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public ItemCategoryType getCategoryType() {
        return categoryType;
    }
}