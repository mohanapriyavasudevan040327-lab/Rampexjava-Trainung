package Day20.ClassTask;

public class RecursionSum {
    static void main(String[] args){

        System.out.println(adder(1,0));


    }
    public static int adder(int num, int sum){
        sum = sum+num;
        if(num == 5){
            return sum;
        }

        num++;

        return adder(num,sum);
    }

}
