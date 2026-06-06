package service.implementation;

import dao.ClientDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Client;
import service.ClientService;

/**
 *
 * @author jeremie
 */
public class ClientServiceImpl extends UnicastRemoteObject implements ClientService{

    // initialize DAO
    ClientDao dao = new ClientDao();
    
    public ClientServiceImpl() throws RemoteException{
    
    }
    
    @Override
    public Client createClientRecord(Client theClient) throws RemoteException {
        return dao.createClient(theClient);
    }

    @Override
    public Client updateClientRecord(Client theClient) throws RemoteException {
        return dao.updateClient(theClient);
    }

    @Override
    public Client deleteClientRecord(Client theClient) throws RemoteException {
        return dao.deleteClient(theClient);
    }

    @Override
    public Client findClientRecordById(Client theClient) throws RemoteException {
        return dao.findClientById(theClient);
    }

    @Override
    public List<Client> findAllClientRecords() throws RemoteException {
        return dao.findAll();
    }
    
}
