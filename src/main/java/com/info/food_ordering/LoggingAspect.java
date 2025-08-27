package com.info.food_ordering;

import com.info.food_ordering.model.FoodOrder;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Aspect
@Component
public class LoggingAspect {

    private final Logger logger= LoggerFactory.getLogger(this.getClass());

    @Pointcut("execution(* com.info.food_ordering.foodcontroller.FoodOrderController.findById(..))")
    public  void loggingpointcut() {

    }


    @Before("loggingpointcut()")
   public void  beforepointcut(JoinPoint jp) {
       logger.info("before findbyid method: " + jp.getSignature() + " " + jp.getArgs()[0].toString());
  }

//    @After("loggingpointcut()")
//    public void afterlog(){
//        logger.info("after save irrespective of exception;works as finally");
//
//    }
//   // @AfterReturning("loggingpointcut()")
@AfterReturning(pointcut ="execution(* com.info.food_ordering.foodcontroller.FoodOrderController.findById(Long))"
        , returning = "foodOrder")
public void returnlog(JoinPoint jp, Optional<FoodOrder> foodOrder){
       logger.info("after findbyid only runs if no exception : {} " ,foodOrder);
  }
//    @AfterThrowing("loggingpointcut()")
//    public void throwlog(){
//        logger.info("error found,runs only if there is an exception");
//    }

    @AfterThrowing(pointcut = "loggingpointcut()",throwing = "ex" )
    public void throwlog(JoinPoint jp,Exception ex){
        logger.info("runs only if there is error in findby id, id not found " + jp.getArgs()[0] + " " +ex.getMessage());

    }


}
