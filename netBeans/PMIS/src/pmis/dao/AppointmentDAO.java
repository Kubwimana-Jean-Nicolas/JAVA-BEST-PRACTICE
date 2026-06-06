
package pmis.dao;

import pmis.model.Appointment;
import pmis.db.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC
 */
public class AppointmentDAO {
      private Connection conn;
    
    public AppointmentDAO() {
        try {
            this.conn = DBConnection.getConnection();
        } catch (SQLException e) {
            System.out.println("Failed to get connection: " + e.getMessage());
        }
}

public boolean addAppointment(Appointment a) {
    String sql = "INSERT INTO appointment (appointmentID, patientID, appointmentDate, appointmentTime, doctor, status) VALUES (?,?,?,?,?,?)";
    
    try {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, a.getAppointmentID());
        stmt.setString(2, a.getPatientID());
        stmt.setDate(3, Date.valueOf(a.getAppointmentDate()));
        stmt.setString(4, a.getAppointmentTime());
        stmt.setString(5, a.getDoctor());
        stmt.setString(6, a.getStatus());
        
        int rows = stmt.executeUpdate();
        return rows > 0;
        
    } catch (SQLException e) {
        System.out.println("Error adding appointment: " + e.getMessage());
        return false;
    }
}
public List<Appointment> getAllAppointments() {
    List<Appointment> appointments = new ArrayList<>();
    String sql = "SELECT * FROM appointment";
    
    try {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        
        while (rs.next()) {
            Appointment a = new Appointment();
            a.setAppointmentID(rs.getString("appointmentid"));
            a.setPatientID(rs.getString("patientid"));
            a.setAppointmentDate(rs.getDate("appointmentdate").toLocalDate());
            a.setAppointmentTime(rs.getString("appointmenttime"));
            a.setDoctor(rs.getString("doctor"));
            a.setStatus(rs.getString("status"));
            
            appointments.add(a);
        }
        
    } catch (SQLException e) {
        System.out.println("Error fetching appointments: " + e.getMessage());
    }
    return appointments;
}
public List<Appointment> searchAppointment(String keyword) {
    List<Appointment> appointments = new ArrayList<>();
    String sql = "SELECT * FROM appointment WHERE appointmentid = ? OR LOWER(patientid) LIKE LOWER(?)";
    
    try {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, keyword);
        stmt.setString(2, "%" + keyword + "%");
        
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            Appointment a = new Appointment();
            a.setAppointmentID(rs.getString("appointmentid"));
            a.setPatientID(rs.getString("patientid"));
            a.setAppointmentDate(rs.getDate("appointmentdate").toLocalDate());
            a.setAppointmentTime(rs.getString("appointmenttime"));
            a.setDoctor(rs.getString("doctor"));
            a.setStatus(rs.getString("status"));
            
            appointments.add(a);
        }
        
    } catch (SQLException e) {
        System.out.println("Error searching appointment: " + e.getMessage());
    }
    return appointments;
}
public boolean updateAppointment(Appointment a) {
    String sql = "UPDATE appointment SET patientid=?, appointmentdate=?, appointmenttime=?, doctor=?, status=? WHERE appointmentid=?";
    
    try {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, a.getPatientID());
        stmt.setDate(2, Date.valueOf(a.getAppointmentDate()));
        stmt.setString(3, a.getAppointmentTime());
        stmt.setString(4, a.getDoctor());
        stmt.setString(5, a.getStatus());
        stmt.setString(6, a.getAppointmentID());
        
        int rows = stmt.executeUpdate();
        return rows > 0;
        
    } catch (SQLException e) {
        System.out.println("Error updating appointment: " + e.getMessage());
        return false;
    }
}
public boolean deleteAppointment(String appointmentID) {
    String sql = "DELETE FROM appointment WHERE appointmentid=?";
    
    try {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, appointmentID);
        
        int rows = stmt.executeUpdate();
        return rows > 0;
    } catch (SQLException e){
        System.out.println("Error deleting appointment:"+ e.getMessage());
        return false;
    }
    }

}