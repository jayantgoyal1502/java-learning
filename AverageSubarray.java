import java.util.Scanner;
public class AverageSubarray{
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
        double avg;
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += arr[i];
        }
        avg = (double)sum/k;
        System.out.println(avg);
        int left = k;
        while(left < n){
            avg -= (double)arr[left - k]/k;
            avg += (double)arr[left]/k;
            System.out.println(avg);
            left++;
        }
    }
}