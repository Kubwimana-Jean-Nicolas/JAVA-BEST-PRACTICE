/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.patient.model;

/**
 *
 * @author ADMIN
 */
public class Patient {
     //declare my client variable 
    private String PatientId;
    private String fullName;
    private int age;
    private String gender;
    private String diagnosis;
     private double consultationFee;
      private String registrationDate;
    
    
    //constructors

    public Patient() {
    }
    //parametric constructor
    public Patient(String PatientId, String fullName, int age, String gender, String diagnosis, double consultationFee, String registrationDate) {
        this.PatientId = PatientId;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
        this.consultationFee = consultationFee;
        this.registrationDate = registrationDate;
    }
    
    //getters

    public String getPatientId() {
        return PatientId;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }
    
    
    //setters

    public void setPatientId(String PatientId) {
        this.PatientId = PatientId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }
    
    
      

    
}
