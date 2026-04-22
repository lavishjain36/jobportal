package com.example.JobPortal.Service;

import com.example.JobPortal.Constants.AppConstants;
import com.example.JobPortal.DTO.ApplicationDto;
import com.example.JobPortal.DTO.UserDto;
import com.example.JobPortal.Entity.ApplicationEntity;
import com.example.JobPortal.Exception.BadRequestException;
import com.example.JobPortal.Exception.ResourceNotFoundException;
import com.example.JobPortal.Exception.UnauthorizedException;
import com.example.JobPortal.Repository.ApplicationRepository;
import com.example.JobPortal.UpdateDto.ApplicationUpdateDto;
import com.example.JobPortal.Utils.AppUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService implements ApplicationServiceInterface {
    
    private static final Logger logger = LoggerFactory.getLogger(ApplicationService.class);
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public ApplicationDto addApplication(ApplicationDto dto) {
        logger.info("Creating application for job seeker ID: {} and job ID: {}", dto.getJobSeekerId(), dto.getJobId());
        ApplicationEntity applicationEntity = new ApplicationEntity();
        UserDto jobSeeker = userService.findUserDetails(dto.getJobSeekerId());
        if (jobSeeker == null) {
            throw new ResourceNotFoundException("Jobseeker details not found");
        }
        if (jobSeeker.getRole() == AppUtils.UserRoles.EMPLOYER) {
            throw new BadRequestException(AppConstants.ONLY_JOBSEEKER_ALLOWED);
        }
        applicationEntity.setEmpId(dto.getEmpId());
        applicationEntity.setStatus(AppUtils.status.PENDING);
        applicationEntity.setJobSeekerId(dto.getJobSeekerId());
        applicationEntity.setResume(jobSeeker.getResumeURL());
        applicationEntity.setJobId(dto.getJobId());
        ApplicationEntity saved = applicationRepository.save(applicationEntity);
        logger.info("Application created successfully with ID: {}", saved.getId());
        return modelMapper.map(saved, ApplicationDto.class);
    }

    @Override
    public ApplicationUpdateDto update(long id, ApplicationUpdateDto dto) {
        logger.info("Updating application with ID: {}", id);
        ApplicationEntity application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.APPLICATION_NOT_FOUND + " with ID: " + id));
        UserDto employer = userService.findUserDetails(application.getEmpId());
        if (employer.getRole() == AppUtils.UserRoles.EMPLOYER) {
            if (dto.getStatus() == AppUtils.status.APPROVED) {
                application.setStatus(AppUtils.status.APPROVED);
            }
            if (dto.getStatus() == AppUtils.status.REJECTED) {
                application.setStatus(AppUtils.status.REJECTED);
            }
        } else {
            throw new UnauthorizedException(AppConstants.UNAUTHORIZED_ACCESS);
        }
        ApplicationEntity updatedApplication = applicationRepository.save(application);
        logger.info("Application updated successfully with ID: {}", id);
        return modelMapper.map(updatedApplication, ApplicationUpdateDto.class);
    }

    @Override
    public List<ApplicationDto> findAll() {
        logger.info("Fetching all applications");
        List<ApplicationEntity> applications = applicationRepository.findAll();
        List<ApplicationDto> applicationList = applications.stream()
                .map((application) -> modelMapper.map(application, ApplicationDto.class))
                .toList();
        logger.info("Found {} applications", applicationList.size());
        return applicationList;
    }

    @Override
    public ApplicationDto findApplicationId(long id) {
        logger.info("Fetching application with ID: {}", id);
        ApplicationEntity applicant = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.APPLICATION_NOT_FOUND + " with ID: " + id));
        return modelMapper.map(applicant, ApplicationDto.class);
    }

    @Override
    public void DeleteApplication(long id) {
        logger.info("Deleting application with ID: {}", id);
        ApplicationEntity applicant = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.APPLICATION_NOT_FOUND + " with ID: " + id));
        UserDto employer = userService.findUserDetails(applicant.getEmpId());
        if (employer.getRole() == AppUtils.UserRoles.JOBSEEKER) {
            throw new UnauthorizedException(AppConstants.UNAUTHORIZED_ACCESS);
        } else {
            applicationRepository.delete(applicant);
            logger.info("Application deleted successfully with ID: {}", id);
        }
    }

    @Override
    public List<ApplicationDto> jobSeeker(long id) {
        logger.info("Fetching applications for job seeker ID: {}", id);
        UserDto role = userService.findUserDetails(id);
        if (role == null) {
            throw new ResourceNotFoundException("Invalid user with ID: " + id);
        }
        List<ApplicationEntity> filtered = applicationRepository.findByJobSeekerId(id);
        List<ApplicationDto> seekerDet = filtered.stream()
                .map(app -> modelMapper.map(app, ApplicationDto.class))
                .toList();
        logger.info("Found {} applications for job seeker ID: {}", seekerDet.size(), id);
        return seekerDet;
    }

    @Override
    public List<ApplicationDto> employer(long id) {
        logger.info("Fetching applications for employer ID: {}", id);
        UserDto role = userService.findUserDetails(id);
        if (role == null) {
            throw new ResourceNotFoundException("Invalid user with ID: " + id);
        }
        List<ApplicationEntity> filtered = applicationRepository.findByEmpId(id);
        List<ApplicationDto> empDet = filtered.stream()
                .map(app -> modelMapper.map(app, ApplicationDto.class))
                .toList();
        logger.info("Found {} applications for employer ID: {}", empDet.size(), id);
        return empDet;
    }
}
