package com.tss.MiniProject.FoodOrderingSystem.model.User;

public enum UserRole {
    ADMIN("admin"),
    CUSTOMER("customer"),
    DELIVERY_AGENT("delivery_agent");

    private final String tableName;

    UserRole(String tableName) {
        this.tableName = tableName;
    }

    public String getTableName() {
        return tableName;
    }

    public UserRole getUserRole(){
        return this;
    }

}
