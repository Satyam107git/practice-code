package com.satag.mycoolapp.rest;

//import com.satag.springboot.util.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {
//    expose '/' endpoint that return "hello world"
    @GetMapping("/")
    public String sayHello(){
        return "hello World8";
    }
    @GetMapping("/workout")
    public String getDailyWorkout() {
        return "Run a hard 5k!";
    }


}

//
//package com.satag.mycoolapp.rest;
//
//import com.satag.mycoolapp.common.Coach;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class FunRestController {
//
//    // define a private field for the dependency
//    private Coach myCoach;
//
////    //constructor injection
////    // define a constructor for dependency injection
////    @Autowired
////    public FunRestController(Coach theCoach) {
////        myCoach = theCoach;
////    }
//
////    //setter injection
////    @Autowired
////    public void setCoach(Coach theCoach){
////        myCoach=theCoach;
////    }
//
//    //using qualifier
////    in constructor injection
//    // define a constructor for dependency injection
//    @Autowired
//    public FunRestController(@Qualifier("tennisCoach") Coach theCoach) {
//        myCoach = theCoach;
//    }
//
//    @GetMapping("/dailyworkout")
//    public String getDailyWorkout() {
//        return myCoach.getDailyWorkout();
//    }
//}