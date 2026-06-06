/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.patient.dao;

import com.patient.model.Patient;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class PatientDao {
    private String jdbcUrl = "jdbc:mysql://localhost:5432/pmis_db";
    private String dbUsername = "root";
    private String dbPasswd = "1234";
    
    
     public Integer registerPatient(Patient patientObj){
        // step 0: surround with try and catch
        try{
            // step1: create connection
            Connection con = DriverManager.getConnection(jdbcUrl , dbUsername , dbPasswd);
            // step 2: prepare the statement
            String sql = "INSERT INTO client (PatientId, fullName , age, gender , diagnosis ,consultationFee,registrationDate) VALUES (? , ? , ? , ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, patientObj.getPatientId());
            pst.setString(2 , patientObj.getFullName());
            pst.setInt(3, patientObj.getAge());
            pst.setString(4, patientObj.getGender());
            pst.setString(5, patientObj.getDiagnosis());
            pst.setDouble(5, patientObj.getConsultationFee());
        
            // step3: execute the statement
            int rowsAffected = pst.executeUpdate();
            // step4: close connection
            con.close();
            return rowsAffected;
            
        }catch(Exception ex){
            ex.printStackTrace();
            return 0;
        }
    }
     
     
     public List<Patient> findAllPatient(){
        try{
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            // prepare statements
            String sql = "SELECT * FROM patient";
            PreparedStatement pst = con.prepareStatement(sql);
            
            // execution
            ResultSet rs = pst.executeQuery();
            List<Patient> clientList = new ArrayList<>();
            while(rs.next()){
                Patient patientObj = new Patient();
                patientObj.setAge(rs.getInt("age"));
                patientObj.setFullName(rs.getString("fullName"));
                patientObj.setPatientId(rs.getString("id"));
                patientObj.setAge(rs.getInt("age"));
                patientObj.setGender(rs.getString("gender"));
                
                clientList.add(patientObj);
            }
            
            // close connection
            con.close();
            return clientList;
            
        }catch(Exception ex){
            ex.printStackTrace();
//            return null;
//            return new ArrayList<>();
            return Collections.EMPTY_LIST;
        }
    }
}
