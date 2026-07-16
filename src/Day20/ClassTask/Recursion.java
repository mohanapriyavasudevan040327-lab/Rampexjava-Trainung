package Day20.ClassTask;

public class Recursion {
    public static void main(String[] args){
           fun(0);
    }
    public static void fun(int a){

        if(a == 5){
            return;
        }
        a++;
        System.out.println(a);
        fun(a);
    }
}
