import java.util.Scanner;
public class PalindromeString{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        int left = 0;
        int right = sentence.length()-1;
        while(left < right){
            if(sentence.charAt(left) != sentence.charAt(right)){
                System.out.println("Given string "+ sentence + " is not a palindrome");
                return;
            }
            left++;
            right--;
        }
        System.out.println("Given string "+sentence+" is a palindrome");
    }
}