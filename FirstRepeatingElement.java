import java.util.HashSet;
import java.util.Scanner;
public class FirstRepeatingElement{

    public static Integer checkRepeater(int[] arr){
        HashSet<Integer> seen = new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(!seen.add(arr[i])){
                return arr[i];
            }
        }
        return null;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        if(n<0){
            System.out.println("Invalid size");
            return;
        }
        System.out.println("Enter elements of array");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Integer result = checkRepeater(arr);
        if(result == null){
            System.out.println("No repeating element");
        }else{
            System.out.println(result);
        }
        
    }
}