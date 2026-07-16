package Day19.CalssTask;

import java.util.Arrays;

public class StreamOddSort {
    public static void main(String[] args){
        int [] arr = {1,2,4,3,5,6,8,11,12,13,9};
        Arrays.stream(arr).filter((n) -> n%2 != 0).sorted().forEach(n->System.out.println(n));

    }
}
