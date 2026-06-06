package controller;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.implementation.*;

/**
 *
 * @author jeremie
 */
public class Server {
    public static void main(String[] args) {
        try{
            // step 1: set properties of server
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            // step 2: configure application registry
            Registry theRegistry = LocateRegistry.createRegistry(8000);
            // step 3: bind service to registry
            theRegistry.rebind("booking-service", new BookingServiceImpl());
            theRegistry.rebind("client-service", new ClientServiceImpl());
            theRegistry.rebind("hotel-service", new HotelServiceImpl());
            theRegistry.rebind("room-service", new RoomServiceImpl());
            theRegistry.rebind("payment-service", new PaymentServiceImpl());
            
            System.out.println("Server is running on port 8000");
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
