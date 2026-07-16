package Day21.ClassTask;

import java.util.Arrays;
public class BubbleSort {
    public static void main(String[] args){
        int [] arr = {5,3,2,1,4,6};
        bubbleSort( arr);

    }


    public static void bubbleSort(int [] arr){
        //how many comparisons
        int n = arr.length;
        int count = 0;
        int swapcount = 0;
        //inner loop compares itself to next element
        for(int i = 0; i < n-1; i++){

            for(int j = 0 ; j < n-1-i; j++){
                if(arr[j] > arr[j+1]){
                    count++;
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                        swapcount++;
                    System.out.println(Arrays.toString(arr));
                }
            }
        }
        System.out.println("After swap:" + Arrays.toString(arr));
        //return arr;
        System.out.println(count+ " Checks");
        System.out.println(swapcount+ " Swaps");
    }
}

