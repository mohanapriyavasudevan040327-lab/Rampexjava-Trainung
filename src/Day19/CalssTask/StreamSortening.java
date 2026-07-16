package Day19.CalssTask;

import java.util.Arrays;
import java.util.ArrayList;
public class StreamSortening {
    public static void main(String[] args){
        int[] arr = {11,2,3,4,5,6,7,8,9,10,1};
        Arrays.stream(arr).filter((n) -> n%2 == 0).sorted().forEach(n->System.out.println(n));

    }
}
