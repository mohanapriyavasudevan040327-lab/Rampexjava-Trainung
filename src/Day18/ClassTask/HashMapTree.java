package Day18.ClassTask;

import java.util.TreeMap;
import java.util.HashMap;
public class HashMapTree {
    public static void main(String[] args){
        TreeMap<Integer, Integer>hm = new TreeMap<Integer, Integer>();
        hm.put(5,90);
        hm.put(6,87);
        hm.put(7,54);
        System.out.println(hm.higherKey(5));;
    }
}
