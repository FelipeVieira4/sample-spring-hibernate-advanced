package com.course.demoHibernate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.course.demoHibernate.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("""
        SELECT DISTINCT s
        FROM Student s
        LEFT JOIN FETCH s.listCourses
        ORDER BY s.id
        """)
    List<Student> findAllWithCourses();

    @Query("""
        SELECT s
        FROM Student s
        JOIN s.listCourses c
        WHERE c.tittle = :tittle
        ORDER BY s.name
        """)
    List<Student> findByCourseTittle(@Param("tittle") String tittle);

    @Query("SELECT s FROM Student s WHERE s.listCourses IS EMPTY")
    List<Student> findWithoutCourses();

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Student s SET s.name = :name WHERE s.id = :id")
    int updateName(@Param("id") Long id, @Param("name") String name);
}