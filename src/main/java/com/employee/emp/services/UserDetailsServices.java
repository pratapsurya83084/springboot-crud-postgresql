package com.employee.emp.services;

import com.employee.emp.entity.UserDetails;

import java.util.List;

public interface UserDetailsServices {
//craete reusable interface methods
    //registr user method

    UserDetails registerUser(UserDetails userDetails);
    List<UserDetails> getAllUser();
    long DeleteUser(long id);
    UserDetails UpdateUser(long id, UserDetails userDetails);
}
