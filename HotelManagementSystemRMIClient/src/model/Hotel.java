package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author jeremie
 */
public class Hotel implements Serializable{
    
    public static final long serialVersionUid = 1L;
    private int id;

    private String name;

    private String location;

    private String receptionPhone;

    private String email;

    private LocalDate startDate;
    
    private List<Room> rooms;

    public Hotel() {
    }

    public Hotel(int id) {
        this.id = id;
    }

    public Hotel(int id, String name, String location, String receptionPhone, String email, LocalDate startDate, List<Room> rooms) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.receptionPhone = receptionPhone;
        this.email = email;
        this.startDate = startDate;
        this.rooms = rooms;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getReceptionPhone() {
        return receptionPhone;
    }

    public void setReceptionPhone(String receptionPhone) {
        this.receptionPhone = receptionPhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }
    
    

}
