package Day21.ClassTask;

import java.util.Arrays;
public class SelectionSort {

    public static void main(String[] args){
        int [] arr = {5,3,2,4,1};
        selectionsort(arr);


    }
    public static void selectionsort(int[] arr){
        int n = arr.length;
        int minIdx = 0;
        for(int i = 0; i < n-1; i++){
            for(int j = i+1; j < n ; j++){
                if(arr[j] < arr[minIdx]){
                    minIdx = j;
                }

            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;

        }
        System.out.println(Arrays.toString(arr));
    }
}
