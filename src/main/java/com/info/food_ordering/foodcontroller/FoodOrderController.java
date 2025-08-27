package com.info.food_ordering.foodcontroller;


import com.info.food_ordering.model.FoodOrder;
import com.info.food_ordering.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/food-orders")
@CrossOrigin(origins="http://localhost:5173/")
public class FoodOrderController {

    @Autowired
    private FoodService fservice;

    @PostMapping("/save")
    public FoodOrder savefood( @RequestBody FoodOrder foodOrder){

        return fservice.savefood(foodOrder);

    }
    @GetMapping("/getAll")
    public List<FoodOrder> getAll(){
        return fservice.getAll();

    }
    @GetMapping("/{id}")
    public Optional<FoodOrder> findById(@PathVariable("id") Long id){

        return fservice.findById(id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id){
         fservice.delete(id);
    }
    @PutMapping("/{id}")
    public FoodOrder update(@PathVariable("id") Long id , @RequestBody FoodOrder foodOrder){
        return fservice.update(id,foodOrder);
    }

    @GetMapping("/customer/{name}")
    public List<FoodOrder> findByName(@PathVariable("name") String name){
        return fservice.findByName(name);
    }
}
