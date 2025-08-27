package com.info.food_ordering.service;

import com.info.food_ordering.model.FoodOrder;

import java.util.List;
import java.util.Optional;

public interface FoodService{

    FoodOrder savefood(FoodOrder foodOrder);

    List<FoodOrder> getAll();

    Optional<FoodOrder> findById(Long id);

    void delete(Long id);

    FoodOrder update(Long id, FoodOrder foodOrder);

    List<FoodOrder> findByName(String name);
}