package Day16.ClassTask;

import java.util.Scanner;
public class NumbersArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n ;i++){
            arr[i] = sc.nextInt();
        }
        //}
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                for(int k = 0; k < arr.length; k++){
//                    int temp = arr[i];
//                    arr[i] = arr[i+1];
//                    arr[i] = temp;
//                    System.out.print(arr[i]);
                    if(i != j && j != k && i != k){
                        System.out.println(arr[i]+ " "+ arr[j]+ " "+arr[k]);
                    }

                }


            }

        }
        sc.close();
    }
}
