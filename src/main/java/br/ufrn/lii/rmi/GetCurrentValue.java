package br.ufrn.lii.rmi;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.Utils;

import java.rmi.RemoteException;

public class GetCurrentValue {

    public static void main(String[] args) {
        try {
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            RequestRDA rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItem tagInt = new TagItem();
            tagInt.setIdStr("Random.Int4");

            ProcessData processData = rda.getCurrentValue(tagInt);
            Utils.printProcessData(processData);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }
    }

}
