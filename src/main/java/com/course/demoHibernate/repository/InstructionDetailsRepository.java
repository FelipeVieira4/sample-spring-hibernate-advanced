package com.course.demoHibernate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.course.demoHibernate.entity.InstructionDetails;

public interface InstructionDetailsRepository extends JpaRepository<InstructionDetails, Long> {

    @Query("""
        SELECT d
        FROM InstructionDetails d
        WHERE LOWER(d.hobby) LIKE LOWER(CONCAT('%', :term, '%'))
        """)
    List<InstructionDetails> searchByHobby(@Param("term") String term);

    @Query("""
        SELECT d
        FROM InstructionDetails d
        WHERE NOT EXISTS (
            SELECT i.id FROM Instructor i WHERE i.instructionDetails = d
        )
        """)
    List<InstructionDetails> findOrphans();

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE InstructionDetails d SET d.hobby = :hobby WHERE d.id = :id")
    int updateHobby(@Param("id") Long id, @Param("hobby") String hobby);
}