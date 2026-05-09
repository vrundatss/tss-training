package com.tss.MiniProject.FoodOrderingSystem.model.enums;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class DynamicCategoryRegistry {

    private static final Map<String, DynamicCategory> dynamicCategories =
            new ConcurrentHashMap<>();

    private DynamicCategoryRegistry() {}

    // ADD CATEGORY
    public static void addCategory(String name) {

        String key = name.toUpperCase();

        if (dynamicCategories.containsKey(key)) {
            throw new IllegalArgumentException("Category already exists: " + key);
        }

        dynamicCategories.put(key, new DynamicCategory(key));
    }

    // CHECK CATEGORY
    public static boolean exists(String name) {
        return dynamicCategories.containsKey(name.toUpperCase());
    }

    // GET CATEGORY
    public static DynamicCategory getCategory(String name) {
        return dynamicCategories.get(name.toUpperCase());
    }

    // GET ALL
    public static Collection<DynamicCategory> getAllDynamicCategories() {
        return Collections.unmodifiableCollection(dynamicCategories.values());
    }


    // ---------------- INNER CLASS ----------------

    public static class DynamicCategory {

        private final String name;

        public DynamicCategory(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return name;
        }
    }
}