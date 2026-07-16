package Day9.ClassTask;

public class FindingDuplicates {
    public static void main(String[] args){
        String[] arr = {"sam","jane","sam","tom","samp"};
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                if(arr[i] == arr[j] && i != j && i < j){
                    System.out.println(arr[j]);
                }
            }
        }
    }
}
