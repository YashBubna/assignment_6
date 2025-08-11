package com.hdfc.policy.repository;

import java.util.*;

public class Repository<T> {
    private Map<String, T> storage = new HashMap<>();

    public void add(String id, T object) {
        storage.put(id, object);
    }

    public T getById(String id) {
        return storage.get(id);
    }

    public void remove(String id) {
        storage.remove(id);
    }

    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }

    public Map<String, T> getStorage() {
        return storage;
    }
}
