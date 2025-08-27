package com.info.food_ordering.dao;

import com.info.food_ordering.model.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodDao extends JpaRepository<FoodOrder, Long> {


    //List<FoodOrder> findByName(String name);

    @Query("SELECT fo FROM  FoodOrder fo WHERE fo.customerName = :cname")
    List<FoodOrder> findByName(@Param("cname") String name);
}
