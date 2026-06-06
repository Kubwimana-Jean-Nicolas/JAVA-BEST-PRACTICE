package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Set;

/**
 *
 * @author jeremie
 */
public class Booking implements Serializable{
    
    public static final long serialVersionUid = 1L;
    private int id;
    
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    private String description;
    
    private int totalAdults;
    
    private int totalChildren;
    
    private Payment payment;
    
    private Client client;
    
    private Set<Room> rooms;

    public Booking() {
    }

    public Booking(int id) {
        this.id = id;
    }

    public Booking(int id, LocalDate startDate, LocalDate endDate, String description, int totalAdults, int totalChildren, Payment payment, Client client, Set<Room> rooms) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
        this.totalAdults = totalAdults;
        this.totalChildren = totalChildren;
        this.payment = payment;
        this.client = client;
        this.rooms = rooms;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTotalAdults() {
        return totalAdults;
    }

    public void setTotalAdults(int totalAdults) {
        this.totalAdults = totalAdults;
    }

    public int getTotalChildren() {
        return totalChildren;
    }

    public void setTotalChildren(int totalChildren) {
        this.totalChildren = totalChildren;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Set<Room> getRooms() {
        return rooms;
    }

    public void setRooms(Set<Room> rooms) {
        this.rooms = rooms;
    }
    
    
}
