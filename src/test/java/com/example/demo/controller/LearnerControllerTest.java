package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.dto.LearnerDTO;
import com.example.demo.entity.Learner;
import com.example.demo.service.LearnerManagementService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class LearnerControllerTest {

    @MockitoBean
    private LearnerManagementService learnerManagementService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCreateLearner_successfully() throws Exception {
        // ARRANGE
        Learner learner = new Learner("pawan2", "test@gmail.com", "1234");
        when(learnerManagementService.createLearner(any())).thenReturn(learner);

        // ACT & ASSERT
        mockMvc.perform(MockMvcRequestBuilders.post("/learner")
                        .contentType("application/json")
                        .content("{\"learnerName\":\"pawan2\",\"learnerEmail\":\"test@gmail.com\",\"learnerPhone\":\"1234\"}"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.learnerName").value("pawan2"));
    }

    @Test
    public void testFetchLearnerSuccessfully() throws Exception {
        // ARRANGE
        List<Learner> learnerList = new ArrayList<>();
        Learner learner = new Learner("test", "test@gmail.com", "1234");
        learnerList.add(learner);

        LearnerDTO learnerDTO = new LearnerDTO("test", "test@gmail.com", "1234");

        when(learnerManagementService.searchLearners("test", "test@gmail.com"))
                .thenReturn(learnerList);
        when(learnerManagementService.convertLearnersToLearnerDTO(learnerList))
                .thenReturn(List.of(learnerDTO));

        // ACT & ASSERT
        mockMvc.perform(MockMvcRequestBuilders.get("/learners")
                        .param("learnerName", "test")
                        .param("learnerEmail", "test@gmail.com")
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$[0].learnerName").value("test"))
                .andExpect(jsonPath("$[0].learnerEmail").value("test@gmail.com"));
    }
}