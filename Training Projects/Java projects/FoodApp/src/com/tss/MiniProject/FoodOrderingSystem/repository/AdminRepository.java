package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;

import java.util.concurrent.ConcurrentMap;

public class AdminRepository extends GenericBaseRepository<Admin> {

    private final DataStore dataStore = DataStore.getInstance();

    @Override
    protected ConcurrentMap<String, Admin> getStore() {
        return dataStore.getAdmins();
    }

    @Override
    protected String getId(Admin admin) {
        return admin.getId();
    }
}