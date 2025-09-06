package com.awzpact.locationmaster.domain;

import lombok.Data;
@Data

public class SignUp {

    private String name;
    private String phoneno;
    private String email;
    private String password;

    

    // Validation logic
    public boolean isValid() {
        if (name == null || name.isEmpty()
                || phoneno == null || phoneno.isEmpty()
                || email == null || email.isEmpty()
                || password == null || password.isEmpty()) {
            return false;
        }

        if (!phoneno.matches("\\d{10}")) {
            return false;
        }
        if (!email.contains("@") || !email.contains(".")) {
            return false;
        }

        return true;
    }
}