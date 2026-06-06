/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.marriott.dao;

import com.marriott.model.Client;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 *
 * @author ADMIN
 */
public class ClientDao {
    //JDBC PROPERTIES
    
    private String jdbcUrl ="jdbc:mysql://localhost:3306/java_thursday_2026";
    private String dbUsername = "root";
    private String dbPasswd = "1234";
    
    //CRUD PROPERTIES
    public Integer registerClient(Client clientObj){
    //step0: surround with try and catch
    try{
        //Step1. create connections to JDBC
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        //step2. prepare statements
        String sql = "INSERT INTO Client(id, name , phone_number, email, age) VALUES(?,?,?,?,?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, clientObj.getNationalId());
        pst.setString (2, clientObj.getName());
        pst.setString(3, clientObj.getPhoneNumber());
        pst.setString (4, clientObj.getEmail());
        pst.setInt(5, clientObj.getAge());
        
        //execute the rows affeted
        int rowsAffected = pst.executeUpdate();
        //close the connection
        con.close();
        return rowsAffected;
        
    }catch(Exception ex){
        ex.printStackTrace();
        return 0;
    }
        
    }    
    
    
  
  // READ ALL - Get all clients from database
public List<Client> getAllClients() {
    //create clientList object
    List<Client> clientList = new ArrayList<>();
    //surround with try and catch
    try {
        //step1: create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        //step2: 
        String sql = "SELECT * FROM Client";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        
        while (rs.next()) {
            Client client = new Client();
            client.setNationalId(rs.getString("id"));
            client.setName(rs.getString("name"));
            client.setPhoneNumber(rs.getString("phone_number"));
            client.setEmail(rs.getString("email"));
            client.setAge(rs.getInt("age"));
            clientList.add(client);
        }
        
        con.close();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    
    return clientList;
}


// SEARCH - Search clients by name
public List<Client> searchClientsByName(String searchName) {
    List<Client> clientList = new ArrayList<>();
    
    System.out.println("Searching for: " + searchName);
    //step0: surrounding with try and catch
    try {
        //step1: create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        //step2: prepare the statement
        String sql = "SELECT * FROM Client WHERE name LIKE ?";
        System.out.println("SQL: " + sql);
        
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, "%" + searchName + "%");
        
        //step3: execute the statement
        ResultSet rs = pst.executeQuery();
        
        int count = 0;
        while (rs.next()) {
            count++;
            System.out.println("Found client #" + count);
            Client client = new Client();
            client.setNationalId(rs.getString("id"));
            client.setName(rs.getString("name"));
            client.setPhoneNumber(rs.getString("phone_number"));
            client.setEmail(rs.getString("email"));
            client.setAge(rs.getInt("age"));
            clientList.add(client);
        }
        
        System.out.println("Total found: " + count);
        //step4 close the connection
        con.close();
        
    } catch (Exception ex) {
        System.out.println("ERROR in search: " + ex.getMessage()); 
        ex.printStackTrace();
    }
    
    return clientList;
}


// UPDATE - Update client information
public Integer updateClient(Client clientObj) {
            //surrounding with try and catch
    try {
        
        //step1: create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        //step2: prepare the statement
        String sql = "UPDATE Client SET name=?, phone_number=?, email=?, age=? WHERE id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, clientObj.getName());
        pst.setString(2, clientObj.getPhoneNumber());
        pst.setString(3, clientObj.getEmail());
        pst.setInt(4, clientObj.getAge());
        pst.setString(5, clientObj.getNationalId());
        
        //step3: execute the statement   
        int rowsAffected = pst.executeUpdate();
        
        //step4: close the connection
        con.close();
        return rowsAffected;
        
    } catch (Exception ex) {
        ex.printStackTrace();
        return 0;
    }
}


// DELETE - Delete client
public Integer deleteClient(String nationalId) {
    //step0: surrounding it with try and catch
    try {
        //step1: create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        
        //step2: prepare statement
        String sql = "DELETE FROM Client WHERE id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, nationalId);
        
        //step3: execute the statement
        int rowsAffected = pst.executeUpdate();
        
       // step4: close connection
        con.close();
        return rowsAffected;
        
    } catch (Exception ex) {
        ex.printStackTrace();
        return 0;
    }
}
  
    }

