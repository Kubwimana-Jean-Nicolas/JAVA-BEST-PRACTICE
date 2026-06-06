/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.patient.dao;

import com.patient.model.Patient;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 *
 * @author ADMIN
 */
public class PatientDAO {
   private Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/PMIS_db",
                "root",
                ""
            );
        } catch (Exception e) {
            System.out.println("Connection error: " + e.getMessage());
            return null;
        }
    }

    public boolean addPatient(Patient p) {
        String sql = "INSERT INTO patient VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getPatientID());
            ps.setString(2, p.getFullName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getGender());
            ps.setString(5, p.getDiagnosis());
            ps.setDouble(6, p.getConsultationFee());
            ps.setDate(7, Date.valueOf(p.getRegistrationDate()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Insert failed: " + e.getMessage());
            return false;
        }
    }
}
