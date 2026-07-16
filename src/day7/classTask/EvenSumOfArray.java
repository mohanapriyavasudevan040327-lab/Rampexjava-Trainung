package day7.classTask;

public class EvenSumOfArray {
    public static void main(String[] args){
        int [] arr = {1,2,3,4,5};
        int sum = 0;
        for(int i = 0; i <= 5; i = i+2){
            //if(i%2 == 0) {

                sum = sum + i;
                System.out.println(sum);
            //}
        }
        System.out.println("Total sum: " +sum);

    }
}
