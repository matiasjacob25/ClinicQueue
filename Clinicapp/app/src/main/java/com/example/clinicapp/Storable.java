package com.example.clinicapp;

import java.io.Serializable;
import android.content.Context;

public interface Storable extends Serializable {
    public String get_path();
    public void load_data(Object a);
    public Serializable get_my_copy();
}
