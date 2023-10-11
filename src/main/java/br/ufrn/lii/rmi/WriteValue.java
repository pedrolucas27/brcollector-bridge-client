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

            int value = (int) (Math.random() * 1000);

            System.out.println("Valor para ser escrito na tag: "+value);

            boolean result = rda.writeValue(tagItem, new GenericData(value));
            if(result){
                System.out.println("Escrita realizada com sucesso.");
            }else{
                System.out.println("Erro na escrita no tag.");
            }

            Thread.sleep(1000);

            ProcessData processData = rda.getCurrentValue(tagItem);
            Utils.printProcessData(processData);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            if(rda != null) rda.disconnect();
        }
    }

}
