package com.example.demo.service;


import com.example.demo.entity.Learner;
import com.example.demo.exception.LearnerNotFoundException;
import com.example.demo.repository.LearnerRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class LearnerManagementServiceTest {


    @Mock
    private LearnerRepository learnerRepository;

    @InjectMocks
    private LearnerManagementService learnerManagementService;


    private Learner learner;


    // Runs once before all test cases
    @BeforeAll
    static void beforeAll() {
        System.out.println("=== Starting Learner Service Tests ===");
    }


    // Runs before every test case
    @BeforeEach
    void beforeEach() {

        learner = new Learner(
                1L,
                "test",
                "test@gmail.com",
                "12345"
        );

        System.out.println("Preparing learner test data");
    }


    @Test
    public void testCreateLearnerSuccessfully() {

        when(learnerRepository.save(learner))
                .thenReturn(learner);


        Learner savedLearner =
                learnerManagementService.createLearner(learner);


        Assertions.assertEquals(1L,
                savedLearner.getLearnerId());

        Assertions.assertEquals("test",
                savedLearner.getLearnerName());

        Assertions.assertEquals("test@gmail.com",
                savedLearner.getLearnerEmail());

        Assertions.assertEquals("12345",
                savedLearner.getLearnerPhone());

        Assertions.assertNotNull(savedLearner);


        verify(learnerRepository, times(1))
                .save(learner);
    }


    @Test
    public void testFetchLearnerByIdSuccessfully()
            throws LearnerNotFoundException {


        when(learnerRepository.findById(1L))
                .thenReturn(Optional.of(learner));


        Learner expectedLearner =
                learnerManagementService.findById(1L);


        Assertions.assertNotNull(expectedLearner);

        Assertions.assertEquals(
                1L,
                expectedLearner.getLearnerId()
        );
    }


    @Test
    public void testFindByIdLearnerNotFoundException() {


        Long learnerId = 100L;


        when(learnerRepository.findById(learnerId))
                .thenReturn(Optional.empty());


        LearnerNotFoundException exception =
                Assertions.assertThrows(
                        LearnerNotFoundException.class,
                        () -> learnerManagementService.findById(learnerId)
                );


        Assertions.assertEquals(
                "Learner not found" + learnerId,
                exception.getMessage()
        );


        verify(learnerRepository,times(1))
                .findById(learnerId);
    }



    // Runs after every test case
    @AfterEach
    void afterEach() {

        clearInvocations(learnerRepository);

        learner = null;

        System.out.println("Cleaning test data");
    }



    // Runs once after all test cases
    @AfterAll
    static void afterAll() {

        System.out.println("=== Learner Service Tests Completed ===");

    }

}