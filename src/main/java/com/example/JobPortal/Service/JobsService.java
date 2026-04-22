package com.example.JobPortal.Service;

import com.example.JobPortal.Constants.AppConstants;
import com.example.JobPortal.DTO.JobsDto;
import com.example.JobPortal.Entity.JobsEntity;
import com.example.JobPortal.Exception.ResourceNotFoundException;
import com.example.JobPortal.Repository.JobRepository;
import com.example.JobPortal.UpdateDto.JobsUpdateDto;
import com.example.JobPortal.Utils.FileUploadUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class JobsService implements JobsServiceInterface {
    
    private static final Logger logger = LoggerFactory.getLogger(JobsService.class);
    
    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public JobsDto createJobs(JobsDto dto) throws IOException {
        logger.info("Creating new job for employer ID: {}", dto.getEmpId());
        JobsEntity jobsEntity = new JobsEntity();
        jobsEntity.setEmpId(dto.getEmpId());
        jobsEntity.setJobRole(dto.getJobRole());
        jobsEntity.setCompanyName(dto.getCompanyName());
        String url = FileUploadUtils.saveFiles(AppConstants.LOGO_UPLOAD_DIR, dto.getCompanyLogo());
        jobsEntity.setCompanyProfile(url);
        jobsEntity.setDescription(dto.getDescription());
        jobsEntity.setSalary(dto.getSalary());
        jobsEntity.setCategory(dto.getCategory());
        jobsEntity.setLocation(dto.getLocation());
        jobsEntity.setDeadLine(dto.getDeadLine());
        JobsEntity savedJob = jobRepository.save(jobsEntity);
        logger.info("Job created successfully with ID: {}", savedJob.getId());
        return modelMapper.map(savedJob, JobsDto.class);
    }

    @Override
    public JobsDto findJobDetails(long id) {
        logger.info("Fetching job details for ID: {}", id);
        JobsEntity job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.JOB_NOT_FOUND + " with ID: " + id));
        return modelMapper.map(job, JobsDto.class);
    }

    @Override
    public List<JobsDto> findAllJobs() {
        logger.info("Fetching all jobs");
        List<JobsEntity> jobs = jobRepository.findAll();
        List<JobsDto> filteredJob = jobs.stream()
                .map((job) -> modelMapper.map(job, JobsDto.class))
                .toList();
        logger.info("Found {} jobs", filteredJob.size());
        return filteredJob;
    }

    @Override
    public void deleteJob(long id) {
        logger.info("Deleting job with ID: {}", id);
        JobsEntity jobId = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.JOB_NOT_FOUND + " with ID: " + id));
        jobRepository.delete(jobId);
        logger.info("Job deleted successfully with ID: {}", id);
    }

    @Override
    public JobsUpdateDto updateJob(long id, JobsUpdateDto dto) throws IOException {
        logger.info("Updating job with ID: {}", id);
        JobsEntity jobsEntity = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.INVALID_ID_TO_UPDATE + ": " + id));

        if (dto.getEmpId() != null) {
            jobsEntity.setEmpId(dto.getEmpId());
        }
        if (dto.getJobRole() != null && !dto.getJobRole().isEmpty()) {
            jobsEntity.setJobRole(dto.getJobRole());
        }
        if (dto.getCategory() != null && !dto.getCategory().isEmpty()) {
            jobsEntity.setCategory(dto.getCategory());
        }
        if (dto.getDescription() != null && !dto.getDescription().isEmpty()) {
            jobsEntity.setDescription(dto.getDescription());
        }
        if (dto.getCompanyName() != null && !dto.getCompanyName().isEmpty()) {
            jobsEntity.setCompanyName(dto.getCompanyName());
        }
        if (dto.getCompanyLogo() != null && !dto.getCompanyLogo().isEmpty()) {
            String url = FileUploadUtils.saveFiles(AppConstants.LOGO_UPLOAD_DIR, dto.getCompanyLogo());
            jobsEntity.setCompanyProfile(url);
        }
        if (dto.getSalary() != null) {
            jobsEntity.setSalary(dto.getSalary());
        }
        if (dto.getLocation() != null && !dto.getLocation().isEmpty()) {
            jobsEntity.setLocation(dto.getLocation());
        }
        if (dto.getDeadLine() != null && !dto.getDeadLine().isEmpty()) {
            jobsEntity.setDeadLine(dto.getDeadLine());
        }
        JobsEntity updatedJob = jobRepository.save(jobsEntity);
        logger.info("Job updated successfully with ID: {}", id);
        return modelMapper.map(updatedJob, JobsUpdateDto.class);
    }

    @Override
    public List<JobsDto> findMatchingOnes(String name) {
        logger.info("Searching jobs by company name: {}", name);
        List<JobsEntity> matched = jobRepository.findByCompanyName(name);
        if (matched == null || matched.isEmpty()) {
            throw new ResourceNotFoundException(AppConstants.COMPANY_NOT_FOUND + ": " + name);
        }
        List<JobsDto> filteredOne = matched.stream()
                .map((job) -> modelMapper.map(job, JobsDto.class))
                .toList();
        logger.info("Found {} jobs for company: {}", filteredOne.size(), name);
        return filteredOne;
    }

    @Override
    public List<JobsDto> findMatchingRoles(String role) {
        logger.info("Searching jobs by role: {}", role);
        List<JobsEntity> matched = jobRepository.findByJobRole(role);
        if (matched == null || matched.isEmpty()) {
            throw new ResourceNotFoundException(AppConstants.ROLE_NOT_FOUND + ": " + role);
        }
        List<JobsDto> filteredOne = matched.stream()
                .map((job) -> modelMapper.map(job, JobsDto.class))
                .toList();
        logger.info("Found {} jobs for role: {}", filteredOne.size(), role);
        return filteredOne;
    }

    @Override
    public List<JobsDto> findMatchingLocations(String location) {
        logger.info("Searching jobs by location: {}", location);
        List<JobsEntity> matched = jobRepository.findByLocation(location);
        if (matched == null || matched.isEmpty()) {
            throw new ResourceNotFoundException(AppConstants.LOCATION_NOT_FOUND + ": " + location);
        }
        List<JobsDto> filtered = matched.stream()
                .map((job) -> modelMapper.map(job, JobsDto.class))
                .toList();
        logger.info("Found {} jobs for location: {}", filtered.size(), location);
        return filtered;
    }

    @Override
    public List<JobsDto> findMatchingSalary(Long salary) {
        logger.info("Searching jobs by salary: {}", salary);
        List<JobsEntity> matched = jobRepository.findBySalary(salary);
        if (matched == null || matched.isEmpty()) {
            throw new ResourceNotFoundException(AppConstants.SALARY_RANGE_NOT_AVAILABLE + ": " + salary);
        }
        List<JobsDto> filtered = matched.stream()
                .map((job) -> modelMapper.map(job, JobsDto.class))
                .toList();
        logger.info("Found {} jobs with salary: {}", filtered.size(), salary);
        return filtered;
    }

    @Override
    public List<JobsDto> findMatchingJobs(String location, String role) {
        logger.info("Searching jobs by location: {} and role: {}", location, role);
        List<JobsEntity> matched = jobRepository.findByLocationAndJobRole(location, role);
        if (matched == null || matched.isEmpty()) {
            throw new ResourceNotFoundException("No jobs found for location: " + location + " and role: " + role);
        }
        List<JobsDto> filtered = matched.stream()
                .map((job) -> modelMapper.map(job, JobsDto.class))
                .toList();
        logger.info("Found {} jobs for location: {} and role: {}", filtered.size(), location, role);
        return filtered;
    }
}
