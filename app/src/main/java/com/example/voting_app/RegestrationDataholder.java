package com.example.voting_app;

public class RegestrationDataholder {
   String Email,FullName,Phone;

    public RegestrationDataholder(String email, String fullName, String phone) {
        Email = email;
        FullName = fullName;
        Phone = phone;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getFullName() {
        return FullName;
    }

    public void setFullName(String fullName) {
        FullName = fullName;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }
}
