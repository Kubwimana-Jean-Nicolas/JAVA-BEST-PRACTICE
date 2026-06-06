package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Hotel;

/**
 *
 * @author jeremie
 */
public interface HotelService extends Remote{
    // method signature / definition
    // returnType methodName(args);
    Hotel createHotelRecord(Hotel theHotel) throws RemoteException;
    Hotel updateHotelRecord(Hotel theHotel) throws RemoteException;
    Hotel deleteHotelRecord(Hotel theHotel) throws RemoteException;
    Hotel findHotelRecordById(Hotel theHotel) throws RemoteException;
    List<Hotel> findAllHotelRecords() throws RemoteException;
    
}
