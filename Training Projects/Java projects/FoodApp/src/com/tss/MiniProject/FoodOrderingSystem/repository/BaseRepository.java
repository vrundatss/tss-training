package com.tss.MiniProject.FoodOrderingSystem.repository;

import java.util.Collection;

public interface BaseRepository<T> {

    void save(T entity);

    T findById(String id);

    Collection<T> findAll();

    void delete(String id);

    void update(T entity);
}