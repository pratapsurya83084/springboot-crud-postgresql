package com.employee.emp.controller;

import com.employee.emp.entity.UserDetails;
import com.employee.emp.services.UserDetailsServiceImpl;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class UserDetailsController {

    private UserDetailsServiceImpl userDetailsServices;

    public UserDetailsController(UserDetailsServiceImpl userDetailsServices) {
        this.userDetailsServices = userDetailsServices;
    }


    @PostMapping("/create-user")
public UserDetails CreateUserDetails(@RequestBody UserDetails userDetails){
    UserDetails savedUser = userDetailsServices.registerUser(userDetails);
 return ResponseEntity.ok(savedUser).getBody();
}

@GetMapping("/getall-user")
public List<UserDetails> getAllUser(){
    return userDetailsServices.getAllUser();
}

//delete user by id
  @DeleteMapping("delete-user")
  public long deleteUserByids(@RequestParam  long id){
    return userDetailsServices.DeleteUser(id);
  }

    //update user
    @PutMapping("update-userdetails")
    public UserDetails  updateUserDetails(@RequestParam long id  , @RequestBody UserDetails userDetails){
    return userDetailsServices.UpdateUser(id,userDetails);
    }
}
