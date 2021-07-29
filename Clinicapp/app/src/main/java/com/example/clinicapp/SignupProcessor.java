package com.example.clinicapp;

public interface SignupProcessor {
    boolean signup(User a);  // return true iff succeeded (common failure reasons: duplicate username)
}
