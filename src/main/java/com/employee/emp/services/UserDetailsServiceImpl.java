package com.employee.emp.services;

import com.employee.emp.entity.UserDetails;
import com.employee.emp.repository.UserDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsServices{

    private final UserDetailsRepository userDetailsRepository;

//    public UserDetailsServiceImpl(UserDetailsRepository userDetailsRepository) {
//        this.userDetailsRepository = userDetailsRepository;
//    }

    @Override
    public UserDetails registerUser(UserDetails userDetails) {
        return userDetailsRepository.save(userDetails);
    }

    @Override
    public List<UserDetails> getAllUser() {
    return  userDetailsRepository.findAll();
    }

    @Override
    public long DeleteUser(long id) {
//UserDetails findUser =  userDetailsRepository.findById(id);
    userDetailsRepository.deleteById(id);
    return id;
    }


    @Override
    public UserDetails UpdateUser(long id , UserDetails userDetails) {

        // validate id  and userDetails and find this id in db then update those details by provided deatails
        //validate

        // 1. Find existing user
        UserDetails user = userDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Update fields
        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());

        // 3. Save updated user
        return userDetailsRepository.save(user);
    }
}
