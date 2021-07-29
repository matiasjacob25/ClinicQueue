package com.example.clinicapp;

import java.io.Serializable;
import android.content.Context;

public interface Storable extends Serializable {
    public String get_path();
    public void save_data();
    public void load_data();
}
