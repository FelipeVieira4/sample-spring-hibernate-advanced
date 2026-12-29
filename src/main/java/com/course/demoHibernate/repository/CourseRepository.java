package com.course.demoHibernate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.course.demoHibernate.entity.Course;
import com.course.demoHibernate.entity.Instructor;

public interface CourseRepository extends JpaRepository<Course, Long> {

    interface CourseSummary {
        String getTittle();
        Long getTotal();
    }

    @Query("""
        SELECT DISTINCT c
        FROM Course c
        LEFT JOIN FETCH c.instructor i
        LEFT JOIN FETCH i.instructionDetails
        LEFT JOIN FETCH c.students
        ORDER BY c.id
        """)
    List<Course> findAllWithDetails();

    @Query("""
        SELECT c
        FROM Course c
        WHERE c.instructor.id = :instructorId
        ORDER BY c.tittle
        """)
    List<Course> findByInstructorId(@Param("instructorId") Long instructorId);

    @Query("""
        SELECT c.tittle AS tittle, COUNT(s.id) AS total
        FROM Course c
        LEFT JOIN c.students s
        GROUP BY c.id, c.tittle
        ORDER BY c.id
        """)
    List<CourseSummary> countStudentsPerCourse();

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Course c SET c.tittle = :tittle WHERE c.id = :id")
    int updateTittle(@Param("id") Long id, @Param("tittle") String tittle);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Course c SET c.instructor = :target WHERE c.instructor = :source")
    int transferCourses(@Param("source") Instructor source, @Param("target") Instructor target);
}