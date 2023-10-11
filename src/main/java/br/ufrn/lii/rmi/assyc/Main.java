package br.ufrn.lii.rmi.assyc;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.rmi.RdaBridge;

import java.rmi.RemoteException;

public class Main {

    public static void main(String[] args) throws RemoteException {
        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            RequestRDA rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            new AssyncRead(rda).execute();
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            System.exit(0);
        }
    }

}
