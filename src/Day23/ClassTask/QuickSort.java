package Day23.ClassTask;

public class QuickSort {
    public static void main(String[] args){
        int [] arr= { 5,6,4,2,8,3};
        int n = arr.length;
        quicksort(arr, 0,n-1);
        System.out.println("Sorted Arry:");
        for(int val : arr){
            System.out.print(val + " ");
        }

    }
    public static void quicksort(int[] arr, int low , int high){
        if(low < high){
            int pi = partition(arr, low, high);
            quicksort(arr, low, pi - 1);
            quicksort(arr, pi+1,high);
        }
    }
    private static int partition(int[]arr, int low, int high){
        int pivot = arr[high];
        int i = low -1;
        for(int j = low; j < high; j++ ){
            if(arr[j] < pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;
        return i+1;
    }
}
