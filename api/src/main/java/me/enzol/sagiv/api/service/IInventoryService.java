package me.enzol.sagiv.api.service;

import me.enzol.sagiv.api.model.IProduct;

import java.util.List;
import java.util.Optional;

public interface IInventoryService<T extends IProduct> {
    List<T> findAll();

    Optional<T> findById(String id);

    T save(T product);

    T getById(String id);

    void deleteById(String id);

    void delete(T product);

    void deleteAll();

    void saveAll();
}