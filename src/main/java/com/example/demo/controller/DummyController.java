package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class DummyController {

    // A simple text endpoint at http://localhost:8080/hello
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, this is a dummy API response!";
    }

    // A JSON endpoint at http://localhost:8080/dummy-data
    @GetMapping("/dummy-data")
    public Map<String, Object> getDummyData() {
        return Map.of(
                "status", "success",
                "message", "Mock data fetched successfully",
                "items", java.util.List.of("Item A", "Item B", "Item C")
        );
    }
}
