package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

/**
 *
 * @author jeremie
 */
@Entity
public class Booking implements Serializable{
    
    public static final long serialVersionUid = 1L;
    @Id
    private int id;
    
    @Column(name = "start_date" , nullable = false)
    private LocalDate startDate;
    
    @Column(name = "end_date" , nullable = false)
    private LocalDate endDate;
    
    private String description;
    
    @Column(name = "total_adults" , nullable = false)
    private int totalAdults;
    
    @Column(name = "total_children" , nullable = false)
    private int totalChildren;
    
    @OneToOne(mappedBy = "booking")
    private Payment payment;
    
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
    
    @ManyToMany
    @JoinTable(
            name = "room_booked",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "room_id")
    )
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
