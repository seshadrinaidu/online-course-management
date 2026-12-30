package com.msn.online_course_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "courses")
@Setter
@Getter
public class CourseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String courseName;
    private String courseCode;
    private String instructorName;
    private Integer durationInWeeks;
    private BigDecimal courseFee;
    private String courseLevel;
    private String courseStatus;
}
