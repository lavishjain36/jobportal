package com.example.JobPortal.DTO;

import com.example.JobPortal.Utils.AppUtils;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplicationDto {
    private Long id;
    @NotNull
     private Long empId;
    @NotNull
     private Long jobSeekerId;

     private String resume;
    @NotNull
     private AppUtils.status status;
    @NotNull
    private Long jobId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public Long getJobSeekerId() {
        return jobSeekerId;
    }

    public void setJobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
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
