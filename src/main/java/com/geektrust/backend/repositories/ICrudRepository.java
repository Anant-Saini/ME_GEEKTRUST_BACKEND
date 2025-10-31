package com.geektrust.backend.repositories;

import java.util.Optional;

public interface ICrudRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    Optional<T> findByName(String name);
    
}
