package com.example.JobPortal.Entity;

import com.example.JobPortal.Utils.AppUtils;
import jakarta.persistence.*;

@Entity
public class ApplicationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long jobSeekerId;
    @Column(nullable = false)
    private Long empId;
    @Column(nullable = false)
    private String resume;
    @Column(nullable = false)
    private Long jobId;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AppUtils.status status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getJobSeekerId() {
        return jobSeekerId;
    }

    public void setJobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public String getResume() {
        return resume;
    }

    public void setResume(String resume) {
        this.resume = resume;
    }

    public AppUtils.status getStatus() {
        return status;
    }

    public void setStatus(AppUtils.status status) {
        this.status = status;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }
}
