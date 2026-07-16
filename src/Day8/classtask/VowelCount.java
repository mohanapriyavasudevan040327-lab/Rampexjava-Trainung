package Day8.classtask;

import java.util.Scanner;
public class VowelCount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        int count = 0;
        for(int i = 0; i < name.length(); i++){
            if(name.charAt(i) == 'a' || name.charAt(i) =='e'|| name.charAt(i) =='i'
                    ||name.charAt(i) =='o'|| name.charAt(i) =='u'){
                count = count++;
            }

        }
        System.out.print("Total vowels:" +count);
    }


}