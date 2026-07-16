package Day13.HomeTask;

import java.util.Scanner;
public class ReverseEveryWord {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] words = s.split(" ");
        for(int i = 0; i <words.length; i++){
            String word = words[i];
            for(int j = word.length(); j >= 0 ;j--){
                System.out.println(word.charAt(j));

            }
            System.out.print(" ");
        }
    }
}
