package br.ufrn.lii.rmi;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.TagItemGroup;

import java.rmi.RemoteException;

public class CreateGroup {

    public static void main(String[] args) {
        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            RequestRDA rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItemGroup group = rda.createGroup("meu-grupo");
            System.out.println("Grupo criado: " + group);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }
    }
}
