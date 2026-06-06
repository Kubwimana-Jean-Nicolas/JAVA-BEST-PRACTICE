package dao;

import java.util.Collections;
import java.util.List;
import model.Payment;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author jeremie
 */
public class PaymentDao {
    // CRUD Operations
    public Payment createPayment(Payment paymentObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.save(paymentObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return paymentObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Payment updatePayment(Payment paymentObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.update(paymentObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return paymentObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Payment deletePayment(Payment paymentObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            // step 2: create transaction CUD
            Transaction tr = ss.beginTransaction();
            // step 3: perfom action
            ss.delete(paymentObj);
            
            // step 4: commit transaction
            tr.commit();
            //ss.beginTransaction().commit();
            // step 5: close session
            ss.close();
            return paymentObj;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public Payment findPaymentById(Payment paymentObj){
        // surround with try and catch
        try{
            // step 1: create Session
            Session ss = HibernateUtil.getSessionFactory()
                    .openSession();
            Payment thePayment = (Payment)ss
                    .get(Payment.class, paymentObj.getId());
            ss.close(); 
            return thePayment;
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
    
    public List<Payment> findAll(){
        try{
            Session ss = HibernateUtil
                    .getSessionFactory().openSession();
            List<Payment> payments = ss
                    .createQuery("SELECT payment FROM Payment payment")
                    .list();
            ss.close();
            return payments;
        }catch(Exception ex){
            ex.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }
}
