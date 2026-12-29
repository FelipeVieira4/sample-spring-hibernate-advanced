package com.course.demoHibernate.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.course.demoHibernate.entity.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    @Query("""
        SELECT i
        FROM Instructor i
        LEFT JOIN FETCH i.instructionDetails
        ORDER BY i.id
        """)
    List<Instructor> findAllWithDetails();

    @Query("SELECT i FROM Instructor i WHERE i.email = :email")
    Optional<Instructor> findByEmail(@Param("email") String email);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Instructor i SET i.email = :email WHERE i.id = :id")
    int updateEmail(@Param("id") Long id, @Param("email") String email);
}