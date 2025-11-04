package org.example.exerciseweek4day3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/name")
    public String getName() {
        return "My name is Nawaf Ibrahim Alfaqih.";
    }

    @GetMapping("/age")
    public int getAge() {
        return 23;
    }

    @GetMapping("/check/status")
    public String getStatus() {
        return "Everything OK!!";
    }

    @GetMapping("/health")
    public String getHealth() {
        return "Server Health is up and running";
    }

    @GetMapping("/names")
    public String[] getNames() {
        return new String[]{"Nawaf", "Ibrahim", "Ali"};
    }


}
