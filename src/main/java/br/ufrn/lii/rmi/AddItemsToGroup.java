package br.ufrn.lii.rmi;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.TagItemGroup;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;
import java.util.List;

public class AddItemsToGroup {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItemGroup group = rda.createGroup("meu-grupo");

            TagItem tagInt = new TagItem();
            tagInt.setIdStr("Random.Int4");

            TagItem tagDouble = new TagItem();
            tagDouble.setIdStr("Random.Real4");

            List<Boolean> success = rda.addItemsToGroup(group, tagInt, tagDouble);

            showResult(success);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }

    private static void showResult(List<Boolean> success) throws RemoteException {
        boolean hasError = success.contains(Boolean.FALSE);
        if(hasError){
            System.out.println("Houve um erro ao adicionar um dos itens ao grupo.");
        }else{
            System.out.println("Todos os itens foram adicionados ao grupo.");
        }
    }
}
