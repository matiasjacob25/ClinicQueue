package com.example.clinicapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public interface UserDatabase extends BasicDatabase{
    public User findByUsername(String s);
    //only look at un-removed data
    //it will return ids in alphabetical order of name
    //findByFilter(null): return list of all ids
    public List<Integer> findByFilter(Filter[] filters);
}
