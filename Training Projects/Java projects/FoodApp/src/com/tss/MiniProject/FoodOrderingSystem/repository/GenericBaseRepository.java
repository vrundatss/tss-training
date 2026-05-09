package com.tss.MiniProject.FoodOrderingSystem.repository;

import java.util.Collection;
import java.util.concurrent.ConcurrentMap;

public abstract class GenericBaseRepository<T> implements BaseRepository<T> {

    protected abstract ConcurrentMap<String, T> getStore();

    protected abstract String getId(T entity);

    @Override
    public void save(T entity) {
        getStore().put(getId(entity), entity);
    }

    @Override
    public T findById(String id) {
        return getStore().get(id);
    }

    @Override
    public Collection<T> findAll() {
        return getStore().values();
    }

    @Override
    public void delete(String id) {
        getStore().remove(id);
    }

    @Override
    public void update(T entity) {
        getStore().put(getId(entity), entity);
    }
}