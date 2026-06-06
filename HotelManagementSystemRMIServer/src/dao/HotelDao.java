package dao;

import java.util.Collections;
import java.util.List;
import model.Hotel;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author jeremie
 */
public class HotelDao {
    // CRUD Operations
    public Hotel createHotel(Hotel hotelObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.save(hotelObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return hotelObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Hotel updateHotel(Hotel hotelObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.update(hotelObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return hotelObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Hotel deleteHotel(Hotel hotelObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.delete(hotelObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return hotelObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Hotel findHotelById(Hotel hotelObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            Hotel theHotel = (Hotel)ss
                    .get(Hotel.class, hotelObj.getId());
            ss.close(); 
            return theHotel;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public List<Hotel> findAll(){
        try{
            Session ss = HibernateUtil
                    .getSessionFactory().openSession();
            List<Hotel> hotels = ss
                    .createQuery("SELECT hotel FROM Hotel hotel")
                    .list();
            ss.close();
            return hotels;
        }catch(Exception ex){
            ex.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }
}
