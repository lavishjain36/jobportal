package com.example.JobPortal.Service;

import com.example.JobPortal.DTO.AuthenticateDto;
import com.example.JobPortal.DTO.UserDto;
import com.example.JobPortal.UpdateDto.UserUpdateDto;

import java.io.IOException;
import java.util.List;

public interface UserServiceInterface {
    UserDto createUser(UserDto dto) throws IOException;
    
    void deleteUser(long id);
    
    List<UserDto> findAllUsers();
    
    UserDto findUserDetails(long id);
    
    UserUpdateDto updateUser(long id, UserUpdateDto dto) throws IOException;
    
    AuthenticateDto authUser(AuthenticateDto dto);
}

