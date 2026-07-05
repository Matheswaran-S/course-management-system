package com.coursemanagement.interfaces;

import com.coursemanagement.exceptions.InvalidCredentialsException;

public interface Authenticable {
    boolean login(String email, String password) throws InvalidCredentialsException;
    void logout();
}
