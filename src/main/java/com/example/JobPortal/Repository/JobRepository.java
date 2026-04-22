package com.example.JobPortal.Repository;

import com.example.JobPortal.Entity.JobsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<JobsEntity, Long> {
    List<JobsEntity> findByCompanyName(String name);
    
    List<JobsEntity> findByJobRole(String role);
    
    List<JobsEntity> findByLocationAndJobRole(String location, String role);
    
    List<JobsEntity> findByLocation(String location);
    
    List<JobsEntity> findBySalary(Long salary);
}
