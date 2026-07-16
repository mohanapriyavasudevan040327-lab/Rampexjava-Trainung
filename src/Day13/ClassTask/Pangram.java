package Day13.ClassTask;

public class Pangram {
    public static void main(String[] args){

    System.out.print(isPangram("the brown fox qickly jumps over the lazy dog"));
}
    public static boolean isPangram(String s) {
        s=s.toLowerCase();
        int letter ='a';
        for (int i = 0; i <= 25; i++) {
            if (s.contains(String.valueOf((char)letter++)) == false) {
                return false;
            }

        }
        return true;
    }
}
