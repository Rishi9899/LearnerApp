package com.example.demo.repository;

import com.example.demo.entity.Learner;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@ActiveProfiles("test")
public class LearnerRepositoryTest {


    @Autowired
    private LearnerRepository learnerRepository;


    @Test
    public void searchLearnersTest() {

        Learner learner = new Learner(
                "test",
                "test@gmail.com",
                "12345"
        );

        Learner savedLearner = learnerRepository.save(learner);

        Assertions.assertNotNull(savedLearner);
        Assertions.assertNotNull(savedLearner.getLearnerId());
    }
}