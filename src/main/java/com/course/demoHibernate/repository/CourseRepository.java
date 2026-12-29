package com.course.demoHibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.demoHibernate.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {}
