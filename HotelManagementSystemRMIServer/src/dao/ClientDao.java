package dao;

import java.util.Collections;
import java.util.List;
import model.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author jeremie
 */
public class ClientDao {
    // CRUD Operations
    public Client createClient(Client clientObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.save(clientObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return clientObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Client updateClient(Client clientObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.update(clientObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return clientObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Client deleteClient(Client clientObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.delete(clientObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return clientObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Client findClientById(Client clientObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            Client theClient = (Client)ss
                    .get(Client.class, clientObj.getId());
            ss.close(); 
            return theClient;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public List<Client> findAll(){
        try{
            Session ss = HibernateUtil
                    .getSessionFactory().openSession();
            List<Client> clients = ss
                    .createQuery("SELECT client FROM Client client")
                    .list();
            ss.close();
            return clients;
        }catch(Exception ex){
            ex.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }
}
