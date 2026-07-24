package com.example.demo.controller;


import com.example.demo.dto.LearnerDTO;
import com.example.demo.entity.Learner;
import com.example.demo.exception.LearnerNotFoundException;
import com.example.demo.service.LearnerManagementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LearnerController {

    @Autowired
    private LearnerManagementService learnerManagementService;

    @PostMapping("/learner")
    public Learner createlearner(@Valid @RequestBody Learner learner) {
     return  learnerManagementService.createLearner(learner);
    }

//    @GetMapping("/learners")
//    public List<Learner> getAllLearners() {
//        return learnerManagementService.getAllLearner();
//    }
//


    @GetMapping("/learners/{learnerId}")
    public Learner findLearnerById(@PathVariable("learnerId") long learnerId) throws LearnerNotFoundException {
        return learnerManagementService.findById(learnerId);
    }
//
//    @GetMapping("/learners/{learnerName}")
//    public Learner getLearnerByName(@PathVariable("learnerName") String learnerName) {
//        return learnerManagementService.findyByLearnerName(learnerName);
//
//    }
@GetMapping("/learners")
public List<LearnerDTO> fetchLearners(
        @RequestParam(value = "learnerName", required = false) String learnerName,
        @RequestParam(value = "learnerEmail", required = false) String learnerEmail) throws LearnerNotFoundException {

    List<Learner> learners= learnerManagementService.searchLearners(learnerName, learnerEmail);

    return learnerManagementService.convertLearnersToLearnerDTO(learners);
    }

}
