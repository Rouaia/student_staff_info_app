package com.atefmousa.collageinfo;

import androidx.annotation.NonNull;

public class StaffInfo {
    private String name;
    private String email;
    private String phoneNumber;

    public StaffInfo(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    @NonNull
    @Override
    public  String toString() {
        return "Name: " + name + "\nEmail: " + email + "\nPhone Number: " + phoneNumber;
    }
}
