package day7.classTask;

public class findminArray {
    public static void main(String[] args){
        int [] num = {3,2,4,1,5};
        int min =7;
        for(int i = 0; i < num.length; i++){
            if(num[i] < min){
                min = num[i];
            }
        }
        System.out.println("Minimun value is "+min);
    }
}
