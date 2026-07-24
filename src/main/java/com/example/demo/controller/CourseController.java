package com.example.demo.controller;


import com.example.demo.entity.Course;
import com.example.demo.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    @Autowired
    private LearnerManagementService learnerManagementService;


    @PostMapping("course/add")
    public Course addCourse(@RequestBody Course course) {
        return learnerManagementService.addCourse(course);
    }

    @GetMapping("course/all")
    public List<Course> getAllCourses() {
        return learnerManagementService.getAllCourses();
    }



}
