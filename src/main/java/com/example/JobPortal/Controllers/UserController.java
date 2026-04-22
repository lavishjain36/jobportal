package com.example.JobPortal.Controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JobPortal.DTO.UserDto;
import com.example.JobPortal.Service.UserService;
import com.example.JobPortal.UpdateDto.UserUpdateDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public ResponseEntity<UserDto> addUser(@ModelAttribute @Valid UserDto dto) throws IOException {
        UserDto savedUser=userService.createUser(dto);
        return new  ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> findUser(@PathVariable long id)
    {
        UserDto user=userService.findUserDetails(id);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> findAll()
    {
        List<UserDto> users=userService.findAllUsers();
        return new ResponseEntity<>(users,HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public void removeUser(@PathVariable long id){
        userService.deleteUser(id);
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<UserUpdateDto> changeUser(@PathVariable long id,@ModelAttribute UserUpdateDto dto) throws IOException {
        UserUpdateDto user=userService.updateUser(id,dto);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }


}
