package com.example.UserManagement;

public class UserResponse {

    private int userID;
    private String name;
    private String email;
    private boolean isAdult;

    public UserResponse(){}

    public UserResponse(int userID, String name, String email, boolean isAdult){

        this.userID=userID;
        this.name=name;
        this.email=email;
        this.isAdult=isAdult;

    }

    public int getUserID(){
        return userID;
    }

    public void setUSERID(int userID){
        this.userID=userID;


    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
        

    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
        

    }

    public boolean getIsAdult(){
        return isAdult;
    }

    public void setIsAdult(boolean isAdult){
        this.isAdult=isAdult;
        

    }
 

}
    

