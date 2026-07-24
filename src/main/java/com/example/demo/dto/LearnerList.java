package com.example.demo.dto;

import com.example.demo.entity.Learner;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LearnerList {


    private List<Long> learnersIds;

}
