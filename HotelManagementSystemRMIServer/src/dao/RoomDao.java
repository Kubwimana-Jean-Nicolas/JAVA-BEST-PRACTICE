package dao;

import java.util.Collections;
import java.util.List;
import model.Room;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author jeremie
 */
public class RoomDao {
    // CRUD Operations
    public Room createRoom(Room roomObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.save(roomObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return roomObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Room updateRoom(Room roomObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.update(roomObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return roomObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Room deleteRoom(Room roomObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.delete(roomObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return roomObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Room findRoomById(Room roomObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            Room theRoom = (Room)ss
                    .get(Room.class, roomObj.getId());
            ss.close(); 
            return theRoom;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public List<Room> findAll(){
        try{
            Session ss = HibernateUtil
                    .getSessionFactory().openSession();
            List<Room> rooms = ss
                    .createQuery("SELECT room FROM Room room")
                    .list();
            ss.close();
            return rooms;
        }catch(Exception ex){
            ex.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }
}
