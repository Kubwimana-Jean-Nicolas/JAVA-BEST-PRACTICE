package dao;

import java.util.Collections;
import java.util.List;
import model.Booking;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author jeremie
 */
public class BookingDao {
    // CRUD Operations
    public Booking createBooking(Booking bookingObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.save(bookingObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return bookingObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Booking updateBooking(Booking bookingObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.update(bookingObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return bookingObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Booking deleteBooking(Booking bookingObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.delete(bookingObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return bookingObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Booking findBookingById(Booking bookingObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            Booking theBooking = (Booking)ss
                    .get(Booking.class, bookingObj.getId());
            ss.close(); 
            return theBooking;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public List<Booking> findAll(){
        try{
            Session ss = HibernateUtil
                    .getSessionFactory().openSession();
            List<Booking> bookings = ss
                    .createQuery("SELECT booking FROM Booking booking")
                    .list();
            ss.close();
            return bookings;
        }catch(Exception ex){
            ex.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }
}
