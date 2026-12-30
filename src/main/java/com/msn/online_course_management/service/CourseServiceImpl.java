package com.msn.online_course_management.service;

import com.msn.online_course_management.entity.CourseEntity;
import com.msn.online_course_management.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService{
    @Autowired
    CourseRepo courseRepo;
    @Override
    public CourseEntity addCourse(CourseEntity courseEntity) {
        return courseRepo.save(courseEntity);
    }

    @Override
    public List<CourseEntity> getAllCourses() {
        return courseRepo.findAll();
    }

    @Override
    public CourseEntity getCourseById(Long id) {
        return courseRepo.findById(id).get();
    }

    @Override
    public CourseEntity updateCourseById(CourseEntity courseEntity, Long id) {
        CourseEntity existingCourse = getCourseById(id);
        existingCourse.setCourseName(courseEntity.getCourseName());
        existingCourse.setCourseCode(courseEntity.getCourseCode());
        existingCourse.setInstructorName(courseEntity.getInstructorName());
        existingCourse.setDurationInWeeks(courseEntity.getDurationInWeeks());
        existingCourse.setCourseFee(courseEntity.getCourseFee());
        existingCourse.setCourseLevel(courseEntity.getCourseLevel());
        existingCourse.setCourseStatus(courseEntity.getCourseStatus());
        return courseRepo.save(existingCourse);
    }


    @Override
    public void deleteCourseById(Long id) {
        courseRepo.deleteById(id);
    }
}
