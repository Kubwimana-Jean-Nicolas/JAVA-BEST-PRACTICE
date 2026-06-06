package service.implementation;

import dao.HotelDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Hotel;
import service.HotelService;

/**
 *
 * @author jeremie
 */
public class HotelServiceImpl extends UnicastRemoteObject implements HotelService{

    // initialize DAO
    HotelDao dao = new HotelDao();
    
    public HotelServiceImpl() throws RemoteException{
    
    }
    
    @Override
    public Hotel createHotelRecord(Hotel theHotel) throws RemoteException {
        return dao.createHotel(theHotel);
    }

    @Override
    public Hotel updateHotelRecord(Hotel theHotel) throws RemoteException {
        return dao.updateHotel(theHotel);
    }

    @Override
    public Hotel deleteHotelRecord(Hotel theHotel) throws RemoteException {
        return dao.deleteHotel(theHotel);
    }

    @Override
    public Hotel findHotelRecordById(Hotel theHotel) throws RemoteException {
        return dao.findHotelById(theHotel);
    }

    @Override
    public List<Hotel> findAllHotelRecords() throws RemoteException {
        return dao.findAll();
    }
    
}
