package com.msn.online_course_management.controller;

import com.msn.online_course_management.entity.CourseEntity;
import com.msn.online_course_management.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// Base : http://localhost:8431/courses
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService courseService;

    // POST : http://localhost:8431/courses
    @PostMapping
    CourseEntity addCourse(@RequestBody CourseEntity courseEntity) {
        return courseService.addCourse(courseEntity);
    }

    // GET : http://localhost:8431/courses
    @GetMapping
    List<CourseEntity> getAllCourses() {
        return courseService.getAllCourses();
    }

    // GET : http://localhost:8431/courses/getCourseById/{id}
    @GetMapping("/getCourseById/{id}")
    CourseEntity getCourseById(@PathVariable("id") Long id) {
        return courseService.getCourseById(id);
    }

    // PUT : http://localhost:8431/courses/updateCourseById/{id}
    @PutMapping("/updateCourseById/{id}")
    CourseEntity updateCourseById(@PathVariable("id") Long id, @RequestBody CourseEntity courseEntity) {
        return courseService.updateCourseById(courseEntity, id);
    }

    // DELETE : http://localhost:8431/courses/deleteCourseById/{id}
    @DeleteMapping("/deleteCourseById/{id}")
    String deleteCourseById(@PathVariable("id") Long id) {
        courseService.deleteCourseById(id);
        return "Course with Id " + id + " Has Removed";
    }
}
