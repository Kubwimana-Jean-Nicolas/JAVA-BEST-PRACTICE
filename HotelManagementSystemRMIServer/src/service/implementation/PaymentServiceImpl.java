package service.implementation;

import dao.PaymentDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Payment;
import service.PaymentService;

/**
 *
 * @author jeremie
 */
public class PaymentServiceImpl extends UnicastRemoteObject implements PaymentService{

    // initialize DAO
    PaymentDao dao = new PaymentDao();
    
    public PaymentServiceImpl() throws RemoteException{
    
    }
    
    @Override
    public Payment createPaymentRecord(Payment thePayment) throws RemoteException {
        return dao.createPayment(thePayment);
    }

    @Override
    public Payment updatePaymentRecord(Payment thePayment) throws RemoteException {
        return dao.updatePayment(thePayment);
    }

    @Override
    public Payment deletePaymentRecord(Payment thePayment) throws RemoteException {
        return dao.deletePayment(thePayment);
    }

    @Override
    public Payment findPaymentRecordById(Payment thePayment) throws RemoteException {
        return dao.findPaymentById(thePayment);
    }

    @Override
    public List<Payment> findAllPaymentRecords() throws RemoteException {
        return dao.findAll();
    }
    
}
