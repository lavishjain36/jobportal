package com.example.JobPortal.Service;

import com.example.JobPortal.Constants.AppConstants;
import com.example.JobPortal.DTO.AuthenticateDto;
import com.example.JobPortal.DTO.UserDto;
import com.example.JobPortal.Entity.UserEntity;
import com.example.JobPortal.Exception.ResourceNotFoundException;
import com.example.JobPortal.Repository.UserRepository;
import com.example.JobPortal.UpdateDto.UserUpdateDto;
import com.example.JobPortal.Utils.FileUploadUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService implements UserServiceInterface {
    
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    @Autowired
    private ModelMapper modelMapper;
    
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDto createUser(UserDto dto) throws IOException {
        logger.info("Creating new user with email: {}", dto.getEmail());
        UserEntity userEntity = new UserEntity();
        String path = FileUploadUtils.saveFiles(AppConstants.RESUME_UPLOAD_DIR, dto.getResume());
        userEntity.setUserName(dto.getUserName());
        userEntity.setEmail(dto.getEmail());
        userEntity.setLocation(dto.getLocation());
        userEntity.setRole(dto.getRole());
        userEntity.setContactNumber(dto.getContactNumber());
        userEntity.setCompanyName(dto.getCompanyName());
        userEntity.setPassword(dto.getPassword());
        String profilePath = FileUploadUtils.saveFiles(AppConstants.PROFILE_UPLOAD_DIR, dto.getProfile());
        userEntity.setProfileURL(profilePath);
        userEntity.setResumeURL(path);
        UserEntity savedUser = userRepository.save(userEntity);
        logger.info("User created successfully with ID: {}", savedUser.getId());
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public void deleteUser(long id) {
        logger.info("Deleting user with ID: {}", id);
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.USER_NOT_FOUND + " with ID: " + id));
        userRepository.delete(user);
        logger.info("User deleted successfully with ID: {}", id);
    }

    @Override
    public List<UserDto> findAllUsers() {
        logger.info("Fetching all users");
        List<UserEntity> users = userRepository.findAll();
        List<UserDto> allUsers = users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
        logger.info("Found {} users", allUsers.size());
        return allUsers;
    }

    @Override
    public UserDto findUserDetails(long id) {
        logger.info("Fetching user details for ID: {}", id);
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.USER_NOT_FOUND + " with ID: " + id));
        return modelMapper.map(user, UserDto.class);
    }
    @Override
    public UserUpdateDto updateUser(long id, UserUpdateDto dto) throws IOException {
        logger.info("Updating user with ID: {}", id);
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.INVALID_ID_TO_UPDATE + ": " + id));
        
        if (dto.getResume() != null && !dto.getResume().isEmpty()) {
            String filePath = FileUploadUtils.saveFiles(AppConstants.RESUME_UPLOAD_DIR, dto.getResume());
            userEntity.setResumeURL(filePath);
        }
        if (dto.getProfile() != null && !dto.getProfile().isEmpty()) {
            String profilePath = FileUploadUtils.saveFiles(AppConstants.PROFILE_UPLOAD_DIR, dto.getProfile());
            userEntity.setProfileURL(profilePath);
        }
        if (dto.getUserName() != null && !dto.getUserName().isEmpty()) {
            userEntity.setUserName(dto.getUserName());
        }
        if (dto.getRole() != null) {
            userEntity.setRole(dto.getRole());
        }
        if (dto.getLocation() != null && !dto.getLocation().isEmpty()) {
            userEntity.setLocation(dto.getLocation());
        }
        if (dto.getPassword() != null) {
            userEntity.setPassword(dto.getPassword());
        }
        if (dto.getContactNumber() != null) {
            userEntity.setContactNumber(dto.getContactNumber());
        }
        if (dto.getCompanyName() != null && !dto.getCompanyName().isEmpty()) {
            userEntity.setCompanyName(dto.getCompanyName());
        }
        if (dto.getEmail() != null && !dto.getEmail().isEmpty()) {
            userEntity.setEmail(dto.getEmail());
        }
        UserEntity updatedUser = userRepository.save(userEntity);
        logger.info("User updated successfully with ID: {}", id);
        return modelMapper.map(updatedUser, UserUpdateDto.class);
    }
    @Override
    public AuthenticateDto authUser(AuthenticateDto dto) {
        logger.info("Authenticating user with email: {}", dto.getEmail());
        UserEntity user = userRepository.findByEmailAndPassword(dto.getEmail(), dto.getPassword())
                .orElseThrow(() -> new ResourceNotFoundException(AppConstants.INVALID_CREDENTIALS));
        logger.info("User authenticated successfully with ID: {}", user.getId());
        return modelMapper.map(user, AuthenticateDto.class);
    }
}
