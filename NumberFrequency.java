import java.util.HashMap;
import java.util.Scanner;
public class NumberFrequency{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array");
        int n = sc.nextInt();
        if(n<=0){
            System.out.println("Invalid array size");
            return;
        }
        System.out.println("Enter elements of the array");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> freq= new HashMap<>();
        for(int num : arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }

        for(HashMap.Entry<Integer,Integer> entry : freq.entrySet()){
            System.out.println(entry.getKey() + " --> "+entry.getValue());
        }
        //System.out.println(freq);
    }
}