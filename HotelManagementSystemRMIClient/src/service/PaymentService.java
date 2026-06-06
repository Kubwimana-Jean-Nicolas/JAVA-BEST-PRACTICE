package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Payment;

/**
 *
 * @author jeremie
 */
public interface PaymentService extends Remote{
    // method signature / definition
    // returnType methodName(args);
    Payment createPaymentRecord(Payment thePayment) throws RemoteException;
    Payment updatePaymentRecord(Payment thePayment) throws RemoteException;
    Payment deletePaymentRecord(Payment thePayment) throws RemoteException;
    Payment findPaymentRecordById(Payment thePayment) throws RemoteException;
    List<Payment> findAllPaymentRecords() throws RemoteException;
    
}
