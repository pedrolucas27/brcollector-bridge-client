package br.ufrn.lii;

import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;

public class Utils {

    public static void printProcessData(ProcessData processData){
        GenericData value = processData.getValue();
        String output = String.format("Data: %s | Qualidade: %s | Valor: %s", processData.getTimeStamp(), processData.getQuality(), value.getStringValue());
        System.out.println(output);
    }

    public static TagItem createTagItem(String idStr, String name) {
        TagItem tagItem = new TagItem();
        tagItem.setIdStr(idStr);
        tagItem.setName(name);
        return tagItem;
    }


}
