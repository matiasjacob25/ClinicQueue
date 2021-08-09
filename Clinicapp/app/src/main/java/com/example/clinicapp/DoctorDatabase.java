package com.example.clinicapp;

public class DoctorDatabase extends Database{
    private DoctorDatabase(){
        super();
    }
    private static DoctorDatabase instance=new DoctorDatabase();
    public static DoctorDatabase getInstance(){ return instance;}
    public static void removeDoctor(int id){
        for(DoctorAppointmentService a: findDoctorById(id).getUpcomingAppointments()){
            AccountManager.cancel_appointment(a.getId());
        }
        instance.removeItem(id);
    }
    public static Doctor findDoctorById(int id){
        return (Doctor)instance.findById(id);
    }
    public static int maxId(){
        return instance.maxKey();
    }
    public static Doctor findDoctorByUsername(String username){return (Doctor)instance.findByUsername(username);}
    @Override
    public String get_path() {
        return "DoctorDatabase";
    }
}