package com.example.demo.service;


import com.example.demo.dto.CohortDTO;
import com.example.demo.dto.LearnerDTO;
import com.example.demo.entity.Cohort;
import com.example.demo.entity.Course;
import com.example.demo.entity.Learner;
import com.example.demo.exception.CohortNotFoundException;
import com.example.demo.exception.LearnerNotFoundException;

import com.example.demo.repository.CohortRepository;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.LearnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LearnerManagementService {

    @Autowired
    private LearnerRepository learnerRepository;

    @Autowired
    private CohortRepository cohortRepository;

    @Autowired
    private CourseRepository courseRepository;


    public Learner createLearner(Learner learner) {

        return learnerRepository.save(learner);

    }

    public List<Learner> getAllLearner() {

        return learnerRepository.findAll();

    }

    @Cacheable(value = "learners", key = "#learnerId")
    public Learner findById(Long learnerId) throws LearnerNotFoundException {

        System.out.println("Fetching from database...");
        Optional<Learner> learner = learnerRepository.findById(learnerId);
        if (learner.isEmpty()) {
            throw new LearnerNotFoundException("Learner not found"+ learnerId);
        }
        return learner.get();
    }

    public List<Learner> searchLearners(String learnerName, String learnerEmail) throws LearnerNotFoundException {

        boolean hasName = StringUtils.hasText(learnerName);
        boolean hasEmail = StringUtils.hasText(learnerEmail);

        List<Learner> result;

        if (hasName && hasEmail) {
            result = learnerRepository.findByLearnerNameAndLearnerEmail(learnerName, learnerEmail);
        } else if (hasName) {
            result = learnerRepository.findByLearnerName(learnerName);
        } else if (hasEmail) {
            result = learnerRepository.findByLearnerEmail(learnerEmail);
        } else {
            result = learnerRepository.findAll();
        }

        if (result.isEmpty()) {
            throw new LearnerNotFoundException("Learner not found"+ learnerName+ learnerEmail);
        }
        return result;
    }

    public Cohort createCohort(Cohort cohort) {
        return cohortRepository.save(cohort);
    }

    public Cohort assignLearnerToCohort(Long learnerId, Long cohortId) throws CohortNotFoundException, LearnerNotFoundException {
        Optional<Cohort>  cohortOptional = cohortRepository.findById(cohortId);
        if (cohortOptional.isEmpty()) {
            throw new CohortNotFoundException("Cohort not found"+cohortId);
        }
        Optional<Learner>  learnerOptional = learnerRepository.findById(learnerId);
        if (learnerOptional.isEmpty()) {
            throw new LearnerNotFoundException("Learner not found"+ learnerId);
        }

        Cohort existingCohort= cohortOptional.get();
        for(Learner learner:existingCohort.getLearners()){
            if(learner.getLearnerId().equals(learnerId)){
                return existingCohort;

            }
        }
        existingCohort.getLearners().add(learnerOptional.get());
        return cohortRepository.save(existingCohort);


    }

    public List<Cohort> getAllCohorts() {
        return cohortRepository.findAll();
    }

    public List<LearnerDTO> convertLearnersToLearnerDTO(List<Learner> learners) {

        List<LearnerDTO> learnerDTOs = new ArrayList<>();
        for(Learner  learner:learners){
            LearnerDTO learnerDTO = new LearnerDTO();
            learnerDTO.setLearnerId(learner.getLearnerId());
            learnerDTO.setLearnerName(learner.getLearnerName());
            learnerDTO.setLearnerEmail(learner.getLearnerEmail());
            learnerDTO.setLearnerPhone(learner.getLearnerPhone());
            List<CohortDTO> cohortDTOs = new ArrayList<>();
            for(Cohort cohort:learner.getCohorts()){
                CohortDTO cohortDTO = new CohortDTO();
                cohortDTO.setCohortId(cohort.getCohortId());
                cohortDTO.setCohortName(cohort.getCohortName());
                cohortDTO.setCohortDescription(cohort.getCohortDescription());


                cohortDTOs.add(cohortDTO);


            }

            learnerDTO.setCohortDTO(cohortDTOs);

            learnerDTOs.add(learnerDTO);
        }

        return learnerDTOs;
    }

    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    public Cohort mapLearnersToCohort(Long cohortId, List<Long> learnersIds) throws CohortNotFoundException {

        Optional<Cohort> cohortOptional = cohortRepository.findById(cohortId);
        if (cohortOptional.isEmpty()) {
            throw new CohortNotFoundException("cohort not found"+cohortId);

        }
        Cohort existingCohort= cohortOptional.get();
        for(Long learnerId:learnersIds){
            Optional<Learner> learnerOptional = learnerRepository.findById(learnerId);
            if (learnerOptional.isPresent()) {
                Learner learnerObj = learnerOptional.get();
                boolean learnerMapped=false;
                for(Learner mappedLearners:existingCohort.getLearners()){
                    if(mappedLearners.getLearnerId().equals(learnerObj.getLearnerId())){
                        learnerMapped=true;
                        break;
                    }
                }
                if(!learnerMapped){
                    existingCohort.getLearners().add(learnerObj);
                }
                }



            }
        return cohortRepository.save(existingCohort);

        }

    public Page<Cohort> fetchPaginatedAndSortedCohorts(int pageSize, int pageNumber, String sortDir, String sortBy) {
       Sort.Direction direction;

       if(sortDir.equals("asc")){
           direction = Sort.Direction.ASC;
       }else{
           direction = Sort.Direction.DESC;
       }

        Pageable pageable= PageRequest.of(pageNumber,pageSize,direction,sortBy);


        return cohortRepository.findAll(pageable);
    }

    public Course addCourse(Course course) {

        if (course.getCohorts() != null) {
            for (Cohort cohort : course.getCohorts()) {
                cohort.setCourse(course);   // Set owning side
            }
        }

        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {

        return courseRepository.findAll();

    }
}
//    public List<Learner> findByLearnerName(String learnerName) {
//        return learnerRepository.findByLearnerName(learnerName);
//
//    }



    //craete

