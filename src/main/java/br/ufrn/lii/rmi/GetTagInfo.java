package br.ufrn.lii.rmi;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;

public class GetTagInfo {

    public static void main(String[] args) {
        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            RequestRDA rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItem tag = new TagItem();
            tag.setIdStr("Random.Int4");

            /*TagInfo tagInfo = rda.getTagInfo(tag);
            System.out.println(tagInfo);*/
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }
    }
}
