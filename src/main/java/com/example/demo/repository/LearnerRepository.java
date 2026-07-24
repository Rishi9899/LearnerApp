package com.example.demo.repository;


import com.example.demo.entity.Learner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface LearnerRepository extends JpaRepository<Learner,Long> {


  List<Learner> findByLearnerName(String learnerName);

  List<Learner> findByLearnerEmail(String learnerEmail);

  List<Learner> findByLearnerNameAndLearnerEmail(String learnerName, String learnerEmail);



    @Query("select l from Learner l where l.learnerName=?1 ")
    public Learner searchMeLearner(String learnerName);

//    @NativeQuery("")
//    public Learner searchBySql(String learnerName);

}
