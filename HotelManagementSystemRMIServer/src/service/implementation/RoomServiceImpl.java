package service.implementation;

import dao.RoomDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Room;
import service.RoomService;

/**
 *
 * @author jeremie
 */
public class RoomServiceImpl extends UnicastRemoteObject implements RoomService{

    // initialize DAO
    RoomDao dao = new RoomDao();
    
    public RoomServiceImpl() throws RemoteException{
    
    }
    
    @Override
    public Room createRoomRecord(Room theRoom) throws RemoteException {
        return dao.createRoom(theRoom);
    }

    @Override
    public Room updateRoomRecord(Room theRoom) throws RemoteException {
        return dao.updateRoom(theRoom);
    }

    @Override
    public Room deleteRoomRecord(Room theRoom) throws RemoteException {
        return dao.deleteRoom(theRoom);
    }

    @Override
    public Room findRoomRecordById(Room theRoom) throws RemoteException {
        return dao.findRoomById(theRoom);
    }

    @Override
    public List<Room> findAllRoomRecords() throws RemoteException {
        return dao.findAll();
    }
    
}
