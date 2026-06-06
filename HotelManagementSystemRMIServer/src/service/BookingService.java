package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Booking;

/**
 *
 * @author jeremie
 */
public interface BookingService extends Remote{
    // method signature / definition
    // returnType methodName(args);
    Booking createBookingRecord(Booking theBooking) throws RemoteException;
    Booking updateBookingRecord(Booking theBooking) throws RemoteException;
    Booking deleteBookingRecord(Booking theBooking) throws RemoteException;
    Booking findBookingRecordById(Booking theBooking) throws RemoteException;
    List<Booking> findAllBookingRecords() throws RemoteException;
    
}
