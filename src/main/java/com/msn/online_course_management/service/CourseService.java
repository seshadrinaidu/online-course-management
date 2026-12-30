package com.msn.online_course_management.service;

import com.msn.online_course_management.entity.CourseEntity;

import java.util.List;

public interface CourseService {
    CourseEntity addCourse(CourseEntity courseEntity);
    List<CourseEntity> getAllCourses();
    CourseEntity getCourseById(Long id);
    CourseEntity updateCourseById(CourseEntity courseEntity, Long id);
    void deleteCourseById(Long id);
}
