
package pmis.dao;

import pmis.model.Patient;
import pmis.db.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class  PatientDAO {
    private Connection conn;
    public PatientDAO(){
        try{
       this.conn = DBConnection.getConnection(); 
    }catch (SQLException e){
        System.out.println("Failed to get connection:"+ e.getMessage());
    }
  }
    
    public boolean addPatient(Patient p){
        String sql = "INSERT INTO patient (patientID,fullName, age, gender , diagnosis,consultationFee, registrationDate) VALUES (?,?,?,?,?,?,?)";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getPatientID());
            stmt.setString(2, p.getFullName());
            stmt.setInt(3, p.getAge());
            stmt.setString(4, p.getGender());
            stmt.setString(5, p.getDiagnosis());
            stmt.setDouble(6, p.getConsultationFee());
            stmt.setDate(7, Date.valueOf(p.getRegistrationDate()));
            
            int rows = stmt.executeUpdate();
            return rows > 0;
        }catch (SQLException e){
            System.out.println("Erroe adding patient:"+ e.getMessage());
            return false;
        }
    }
    
    
    public List<Patient> getAllPatients(){
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patient";
        try{
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()){
                Patient p = new Patient();
                p.setPatientID(rs.getString("patientID"));
                p.setFullName(rs.getString("fullname"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setDiagnosis(rs.getString("diagnosis"));
                p.setConsultationFee(rs.getDouble("consultationFee"));
                p.setRegistrationDate(rs.getDate("registrationDate").toLocalDate());
                
                patients.add(p);
            }
            }catch (SQLException e){
                    System.out.println("Error fetching patients:"+ e.getMessage());
                    }
            return patients;
            }

        
    
    public List<Patient> searchPatient(String keyword) {
    List<Patient> patients = new ArrayList<>();
    String sql = "SELECT * FROM patient WHERE patientid = ? OR LOWER(fullname) LIKE LOWER(?)";
    
    try {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, keyword);
        stmt.setString(2, "%" + keyword + "%");
        
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            Patient p = new Patient();
            p.setPatientID(rs.getString("patientid"));
            p.setFullName(rs.getString("fullname"));
            p.setAge(rs.getInt("age"));
            p.setGender(rs.getString("gender"));
            p.setDiagnosis(rs.getString("diagnosis"));
            p.setConsultationFee(rs.getDouble("consultationfee"));
            p.setRegistrationDate(rs.getDate("registrationdate").toLocalDate());
            
            patients.add(p);
        }
        
    } catch (SQLException e) {
        System.out.println("Error searching patient: " + e.getMessage());
    }
    return patients;
    }
    

   public boolean updatePatient(Patient p) {
       String sql = "UPDATE patient SET fullname=?,age=?,gender=?, diagnosis=?, consultationfee=? WHERE patientid=?";
       
       try{
           PreparedStatement stmt = conn.prepareStatement(sql);
           stmt.setString(1, p.getFullName());
           stmt.setInt(2, p.getAge());
           stmt.setString(3, p.getGender());
           stmt.setString(4, p.getDiagnosis());
           stmt.setDouble(5, p.getConsultationFee());
           stmt.setString(6, p.getPatientID());
           
           int rows = stmt.executeUpdate();
           return rows > 0;
       } catch(SQLException e){
           System.out.println("Error updating patient:" +e.getMessage());
           return false;
       } 
       }
    
    public boolean deletePatient(String patientID) {
        String sql = "DELETE FROM patient WHERE patientid=?";
        
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, patientID);
            
            int rows = stmt.executeUpdate();
            return rows > 0;
            
        }catch (SQLException e){
            System.out.println("Error deleting patient:"+ e.getMessage());
            return false;
        }
    }
}





 

