package day7.classTask;

public class findmaxArray {
    public static void maiin(String[] args){
        int [] num = {1,3,5,2,4};
        int max = 0;
        for(int i = 0; i < num.length; i++){
            if(num[i] > max){
                max = num[i];
            }
        }
        System.out.println("Maximum value is "+max);
    }
}
