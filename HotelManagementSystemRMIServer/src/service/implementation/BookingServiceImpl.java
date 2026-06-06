package service.implementation;

import dao.BookingDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Booking;
import service.BookingService;

/**
 *
 * @author jeremie
 */
public class BookingServiceImpl extends UnicastRemoteObject implements BookingService{

    // initialize DAO
    BookingDao dao = new BookingDao();
    
    public BookingServiceImpl() throws RemoteException{
    
    }
    
    @Override
    public Booking createBookingRecord(Booking theBooking) throws RemoteException {
        return dao.createBooking(theBooking);
    }

    @Override
    public Booking updateBookingRecord(Booking theBooking) throws RemoteException {
        return dao.updateBooking(theBooking);
    }

    @Override
    public Booking deleteBookingRecord(Booking theBooking) throws RemoteException {
        return dao.deleteBooking(theBooking);
    }

    @Override
    public Booking findBookingRecordById(Booking theBooking) throws RemoteException {
        return dao.findBookingById(theBooking);
    }

    @Override
    public List<Booking> findAllBookingRecords() throws RemoteException {
        return dao.findAll();
    }
    
}
