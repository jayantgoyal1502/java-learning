import java.util.Scanner;
public class MaxSumSubarray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array");
        int n = sc.nextInt();
        if(n<= 0 ){
            System.out.println("Please enter valid array size");
            return;
        }
        System.out.println("Enter elements of array");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the size of subarray");
        int k = sc.nextInt();
        if(k <= 0){
            System.out.println("Please enter valid subarray size");
            return;
        }
        if(k > n){
            System.out.println("Subarray size cannot be greater than array size");
            return;
        }
        int currentSum = 0;
        
        for(int i=0;i<k;i++){
            currentSum += arr[i];
        }
        int maxSubarraySum = currentSum;
        int left = k;
        while(left < n){
            currentSum -= arr[left-k];
            currentSum += arr[left];
            maxSubarraySum = Math.max(maxSubarraySum, currentSum);
            left++;
        }
        System.out.println("Maxium sum subarray of size "+ k + " = " + maxSubarraySum);
    }
}