import java.util.Scanner;
public class ValidAnagram{

    public static boolean isAnagram(String s, String t){
        if(s.length() != t.length()){
            return false;
        }
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            int index = s.charAt(i)-'a';
            freq[index]++;
        }
        for(int i=0;i<t.length();i++){
            int index = t.charAt(i)-'a';
            freq[index]--;
        }
        for(int i=0;i<26;i++){
            if(freq[i] != 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string");
        String s = sc.nextLine();
        System.out.println("Enter second string");
        String t = sc.nextLine();
        if(isAnagram(s, t)){
            System.out.println("Strings "+ s +" and "+ t +" are anagrams");
            return;
        }
        System.out.println("Strings "+ s + " and " + t + " are not anagrams");
    }
}