package Day18.ClassTask;

import java.util.*;
public class HashMapMin {
    public static void main(String[] args){
        HashMap<String,Integer>hm = new HashMap<String, Integer>();
        hm.put("Sasmitha",70);
        hm.put("Mohana", 90);
        hm.put("Bala", 85);
        hm.put("Banu", 75);
        int min = Integer.MAX_VALUE;
        String name = "";
        for(Map.Entry<String, Integer>e: hm.entrySet()){
            if(e.getValue()< min){
                min = e.getValue();
                name = e.getKey();
            }
        }
        System.out.println(min);
        System.out.println(name);
    }
}
