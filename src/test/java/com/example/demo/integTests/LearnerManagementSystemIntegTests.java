package com.example.demo.integTests;

import com.example.demo.entity.Learner;
import com.example.demo.repository.LearnerRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class LearnerManagementSystemIntegTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LearnerRepository learnerRepository;

    private Learner pawan;
    private Learner ramesh;

    @BeforeEach
    public void setUp() {
        pawan = learnerRepository.save(new Learner("pawan2", "pawan2@gmail.com", "1234"));
        ramesh = learnerRepository.save(new Learner("ramesh", "ramesh@gmail.com", "5678"));
    }

    @AfterEach
    public void tearDown() {
        learnerRepository.deleteAll();
    }

    @Test
    public void testCreateLearner_successfully() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/learner")
                        .contentType("application/json")
                        .content("{\"learnerName\":\"newLearner\",\"learnerEmail\":\"new@gmail.com\",\"learnerPhone\":\"9999\"}"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.learnerName").value("newLearner"));
    }

    @Test
    public void testFindLearnerById_successfully() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/learners/" + pawan.getLearnerId())
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.learnerName").value("pawan2"))
                .andExpect(jsonPath("$.learnerEmail").value("pawan2@gmail.com"));
    }

    @Test
    public void testFindLearnerById_notFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/learners/9999")
                        .contentType("application/json"))
                .andDo(print())
                .andExpect(status().isNotFound());
    }

    @Test
    public void testFetchLearners_byNameOnly() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/learners")
                        .param("learnerName", "pawan2")
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].learnerName").value("pawan2"));
    }

    @Test
    public void testFetchLearners_byEmailOnly() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/learners")
                        .param("learnerEmail", "ramesh@gmail.com")
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].learnerEmail").value("ramesh@gmail.com"));
    }

    @Test
    public void testFetchLearners_byNameAndEmail() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/learners")
                        .param("learnerName", "pawan2")
                        .param("learnerEmail", "pawan2@gmail.com")
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].learnerName").value("pawan2"));
    }

    @Test
    public void testFetchLearners_noParams_returnsAll() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/learners")
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    public void testFetchLearners_noMatch_throwsNotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/learners")
                        .param("learnerName", "doesnotexist")
                        .contentType("application/json"))
                .andDo(print())
                .andExpect(status().isNotFound());
    }
}