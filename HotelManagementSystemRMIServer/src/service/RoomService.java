package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Room;

/**
 *
 * @author jeremie
 */
public interface RoomService extends Remote{
    // method signature / definition
    // returnType methodName(args);
    Room createRoomRecord(Room theRoom) throws RemoteException;
    Room updateRoomRecord(Room theRoom) throws RemoteException;
    Room deleteRoomRecord(Room theRoom) throws RemoteException;
    Room findRoomRecordById(Room theRoom) throws RemoteException;
    List<Room> findAllRoomRecords() throws RemoteException;
    
}
