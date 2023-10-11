package br.ufrn.lii.rmi;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.Utils;

import java.rmi.RemoteException;

public class WriteValue {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItem tagItem = Utils.createTagItem("Bucket Brigade.Int2", "Brigade.Int2");

            boolean result = rda.writeValue(tagItem, new GenericData(71));
            if(result){
                System.out.println("Escrita realizada com sucesso.");
            }else{
                System.out.println("Erro na escrita no tag.");
            }

            ProcessData processData = rda.getCurrentValue(tagItem);
            Utils.printProcessData(processData);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }

}
