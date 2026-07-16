package Day8.classtask;

public class StringLength {
    public static void main(String[] args){
        String name = "Sasmitha";
        int n = name.length();
        for(int i = n-1; i >= 0; i--){
            System.out.print(name.charAt(i));
        }
        //System.out.print(name.charAt(1)); // used to accesses a specific char in string
    }
}
