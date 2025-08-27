package com.info.food_ordering.serviceimpl;

import com.info.food_ordering.dao.FoodDao;
import com.info.food_ordering.model.FoodOrder;
import com.info.food_ordering.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodDao foodDao;
    @Override
    public FoodOrder savefood(FoodOrder foodOrder) {
        return foodDao.save(foodOrder);
    }

    @Override
    public List<FoodOrder> getAll() {
        return foodDao.findAll();
    }

    @Override
    public Optional<FoodOrder> findById(Long id) {
        return foodDao.findById(id);
    }

    @Override
    public void delete(Long id) {
        foodDao.deleteById(id);
    }

    @Override
    public FoodOrder update(Long id, FoodOrder foodOrder) {
        Optional<FoodOrder> existingorder = foodDao.findById(id);
        if(existingorder.isPresent()){
            foodOrder.setId(id);
            return foodDao.save(foodOrder);
        }else{
            return null;

        }
    }

    @Override
    public List<FoodOrder> findByName(String name) {
        return foodDao.findByName(name);
    }


}


