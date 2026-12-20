import java.util.Scanner;
public class PrefixSum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        System.out.println("Enter the elements of array");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int[] prefix = new int[n];
        prefix[0] = arr[0];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1]+arr[i];
        }
        System.out.println("Prefix Sum array : ");
        for(int i=0;i<n;i++){
            System.out.print(prefix[i] + " ");
        }
        System.out.println(" ");
        System.out.println("Sum from index 2 to 4 : " + (prefix[4]-prefix[1]));
    }
}