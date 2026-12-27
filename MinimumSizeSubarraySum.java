import java.util.Scanner;
public class MinimumSizeSubarraySum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        if(n<=0){
            System.out.println("Please enter valid size");
            return;
        }
        int[] arr = new int[n];
        System.out.println("Please enter elements of array");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Please enter target value");
        int target = sc.nextInt();
        int left = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;
        for(int right = 0; right<n; right++){
            sum += arr[right];
            while(sum >= target){
                minLength = Math.min(minLength, right-left+1);
                sum-=arr[left];
                left++;
            }
        }
        if(minLength == Integer.MAX_VALUE){
            System.out.println(0);
        }else{
            System.out.println(minLength);
        }
    }
}