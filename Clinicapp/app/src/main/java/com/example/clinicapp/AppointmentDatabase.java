package com.example.clinicapp;

public class AppointmentDatabase extends Database{
    private AppointmentDatabase(){
        super();
    }
    private static BasicDatabase instance=new AppointmentDatabase();
    public static AppointmentDatabase getInstance(){ return (AppointmentDatabase)instance;}
    public static void cancelAppointment(int id){instance.removeItem(id);}
    public static void addAppointment(Appointment a){
        instance.addItem(a);
    }
    public static Appointment findAppointmentById(int id){
        return (Appointment)instance.findById(id);
    }
    public static int maxId(){
        return instance.maxKey();
    }
    @Override
    public String get_path() {
        return "AppointmentDatabase";
    }
}
