package model;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

/**
 *
 * @author jeremie
 */
@Entity
public class Client implements Serializable{
    
    public static final long serialVersionUid = 1L;
    
    @Id
    private int id;
    @Column(name = "first_name" , nullable = false)
    private String firstName;
    
    @Column(name = "last_name" , nullable = false)
    private String lastName;
    
    @Column(name = "national_id",unique = true , nullable = true)
    private String nationalId;
    
    private int age;
    
    @Column(name = "phone_number",unique = true , nullable = true)
    private String phoneNumber;
    
    @Column(name = "email",unique = true , nullable = true)
    private String email;
    private String address;
    
    @OneToMany(mappedBy = "client")
    private List<Booking> bookings;

    public Client() {
    }

    public Client(int id) {
        this.id = id;
    }

    public Client(int id, String firstName, String lastName, String nationalId, int age, String phoneNumber, String email, String address, List<Booking> bookings) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nationalId = nationalId;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.bookings = bookings;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }
    
    
}
