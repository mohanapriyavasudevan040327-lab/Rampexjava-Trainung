package Day8.classtask;

import java.util.Arrays;
public class FindSecondMax {
    public static void main(String[] args){
        int max = 0;
        int smax = 0;
        int [] num = {1,2,4,3,5};
        for(int i = 0; i < num.length; i++){
            if(num[i] > max){
                max = num[i];
            }else if(num[i] > smax && num[i] != max){
                smax = num[i];
            }

        }
        System.out.println("Maximun value: "+max);
        System.out.print("Second max :"+smax);

    }
}
