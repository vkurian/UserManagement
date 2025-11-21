package com.example.UserManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
 


@RestController
public class UserController {
    @Autowired
    private UserService userservice;

    @PostMapping("/api/user/create")
    public UserResponse CreateUserRequest(@RequestBody CreateUserRequest req){
        boolean Adult=userservice.isAdult(req.getAge());
        int userID= userservice.generateUserId();

        return new UserResponse(userID, req.getName(),req.getEmail(), Adult);
    }

    



    
}
