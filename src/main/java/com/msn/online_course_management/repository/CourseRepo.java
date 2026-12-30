package com.msn.online_course_management.repository;

import com.msn.online_course_management.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<CourseEntity,Long> {
}
