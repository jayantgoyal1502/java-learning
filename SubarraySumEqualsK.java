import java.util.Scanner;
import java.util.HashMap;
public class SubarraySumEqualsK{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        if(n <= 0){
            System.out.println("Please enter a valid size");
            return;
        }
        System.out.println("Enter elements of the array");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the required sum : K");
        int k = sc.nextInt();
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int count = 0;
        int currentSum = 0;
        for(int num : arr){
            currentSum += num;
            int requiredSum = currentSum - k;
            count += map.getOrDefault(requiredSum,0);
            map.put(currentSum, map.getOrDefault(currentSum,0)+1);
        }
        System.out.println("The number of subarrays having sum = K are "+ count);
    }
}