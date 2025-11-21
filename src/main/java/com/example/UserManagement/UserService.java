package com.example.UserManagement;



import org.springframework.stereotype.Service;

@Service
public class UserService {

    public boolean isAdult( int age){
    
        if(age>=18){
            return true;
        }
        else if(age<18 && age>0){
            return false;
        }
        else{
            //throw new IllegalArgumentException("Invalid operation: " + age);
            throw new IllegalArgumentException("Invalid Entry:" + age);
        }

    }

    public int generateUserId(){
        int random= (int)(Math.random()*1000 + 99999);
        return random;
    }
    
}
