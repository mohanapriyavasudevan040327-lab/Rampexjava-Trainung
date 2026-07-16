package Day13.ClassTask;

import java.util.Arrays;
public class SumOfArray {
    public static void main(String[] args){
        int num = 0;
        int[] arr = {2,7,11,15};
        for(int i =0; i < arr.length; i++){
            for(int j = 0; j < arr.length;j++){
                num = arr[i]+arr[j];
                System.out.println(num);
            }


        }
    }
}
