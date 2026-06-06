package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Client;

/**
 *
 * @author jeremie
 */
public interface ClientService extends Remote{
    // method signature / definition
    // returnType methodName(args);
    Client createClientRecord(Client theClient) throws RemoteException;
    Client updateClientRecord(Client theClient) throws RemoteException;
    Client deleteClientRecord(Client theClient) throws RemoteException;
    Client findClientRecordById(Client theClient) throws RemoteException;
    List<Client> findAllClientRecords() throws RemoteException;
    
}
