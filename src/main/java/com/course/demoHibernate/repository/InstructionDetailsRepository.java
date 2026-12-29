package com.course.demoHibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.course.demoHibernate.entity.InstructionDetails;

public interface InstructionDetailsRepository extends JpaRepository<InstructionDetails, Long>{
    
}
