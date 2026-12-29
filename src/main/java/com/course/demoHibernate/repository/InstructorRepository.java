package com.course.demoHibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.course.demoHibernate.entity.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long>{
    
}
