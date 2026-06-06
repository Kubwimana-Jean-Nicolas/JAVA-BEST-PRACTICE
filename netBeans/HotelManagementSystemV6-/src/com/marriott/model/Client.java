/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.marriott.model;

/**
 *
 * @author ADMIN
 */
public class Client {
    //declare my client variable 
    private String nationalId;
    private String name;
    private String phoneNumber;
    private String email;
    private Integer age;
    
    //constructors

    public Client() {
    }

    public Client(String NationalId, String Name, String PhoneNumber, String Email, Integer age) {
        this.nationalId = NationalId;
        this.name = Name;
        this.phoneNumber = PhoneNumber;
        this.email = Email;
        this.age = age;
    }
    
    
    //getters

    public String getNationalId() {
        return nationalId;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAge() {
        return age;
    }
    
    //setters

    public void setNationalId(String NationalId) {
        this.nationalId = NationalId;
    }

    public void setName(String Name) {
        this.name = Name;
    }

    public void setPhoneNumber(String PhoneNumber) {
        this.phoneNumber = PhoneNumber;
    }

    public void setEmail(String Email) {
        this.email = Email;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
    
    
}
