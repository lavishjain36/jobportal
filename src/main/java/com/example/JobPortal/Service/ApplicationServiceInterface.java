package com.example.JobPortal.Service;

import com.example.JobPortal.DTO.ApplicationDto;
import com.example.JobPortal.UpdateDto.ApplicationUpdateDto;

import java.util.List;

public interface ApplicationServiceInterface {

    public ApplicationDto addApplication(ApplicationDto dto);

    public ApplicationUpdateDto update(long id, ApplicationUpdateDto dto);

    public List<ApplicationDto> findAll();

    public ApplicationDto findApplicationId(long id);

    public void DeleteApplication(long id);
    public List<ApplicationDto> jobSeeker(long id);
    public List<ApplicationDto> employer(long id);
}

