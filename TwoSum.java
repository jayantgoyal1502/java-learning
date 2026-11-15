import java.util.HashMap;
import java.util.Scanner;

public class TwoSum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        if(n<0){
            System.out.println("Invalid size");
            return;
        }
        if(n == 0){
            System.out.println("Array is empty");
            return;
        }
        System.out.println("Enter elements of array");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target element");
        int target = sc.nextInt();
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int i=0;i<n;i++){
            int comp = target-arr[i];
            if(freq.containsKey(comp)){
                System.out.println(freq.get(comp)+" "+ i);
                return;
            }
            freq.put(arr[i],i);
        }
        System.out.println("No pair found");
    }
}