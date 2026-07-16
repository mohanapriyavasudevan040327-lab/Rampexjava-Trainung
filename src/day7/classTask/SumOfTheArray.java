package day7.classTask;

public class SumOfTheArray {
    public static void main(String[] args){
        int [] arr = {1,2,3,4,5};
        //int sum =arr[0]+arr[1]+arr[2]+arr[3]+arr[4];
        //System.out.println(sum);
        int sum = 0;
        for(int i = 0; i < 5; i++){

            sum = sum+i;
            System.out.println(sum);
        }
        System.out.println("Total sum: " +sum);

    }
}
