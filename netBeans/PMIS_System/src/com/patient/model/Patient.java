/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.patient.model;

import java.time.LocalDate;

/**
 *
 * @author ADMIN
 */
public class Patient {
    private String patientId;
    private String fullName;
    private int age;
    private String gender;
    private String diagnosis;
    private double consultationFee;
    private LocalDate registrationDate;
    
    public Patient(String patientID, String fullName, int age, String gender,String diagnosis, double consultationFee, LocalDate registrationDate ){
        this.patientId = patientID;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
        this.consultationFee = consultationFee;
        this.registrationDate  = registrationDate;
        
    }
    
    public String getPatientID(){ return patientId;}
    public String getFullName(){return fullName;}
    public int getAge() {return age;}
    public String getGender(){return gender;}
    public String getDiagnosis(){return diagnosis;}
    public double getConsultationFee(){return consultationFee;}
    public LocalDate getRegistrationDate () {return registrationDate;}
    
}
