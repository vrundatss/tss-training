package com.tss.MiniProject.FoodOrderingSystem.model.Category;

public enum ItemCategoryType {

    CHINESE(1),
    PUNJABI(2),
    SOUTH_INDIAN(3),
    GUJARATI(4),
    ITALIAN(5),
    MEXICAN(6),
    FAST_FOOD(7),
    DESSERT(8),
    COMBO(9),
    BEVERAGE(10);

    private final int id;

    ItemCategoryType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    //Converting DB id to Enum
    public static ItemCategoryType fromId(int id) {
        for (ItemCategoryType type : values()) {
            if (type.id == id) {
                return type;
            }
        }
        return null;
    }
}