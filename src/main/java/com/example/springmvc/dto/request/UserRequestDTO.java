package com.example.springmvc.dto.request;

import java.io.Serializable;

public class UserRequestDTO implements Serializable {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    public UserRequestDTO(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }


    public String getFirstName() {
        return firstName;
    }

    public void getlastName() {
        this.firstName = lastName;
    }       

    public String getPhone() {
        return phone;
    }

    public String getEmail(){
        return email;
    }

}
