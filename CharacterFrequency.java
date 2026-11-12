import java.util.Scanner;
public class CharacterFrequency{

    public static void printFrequency(String s){
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            int index = s.charAt(i) - 'a';
            freq[index]++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>=1){
                char ch = (char)('a' + i);
                System.out.println(""+ ch + ":" + freq[i]);
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence");
        String sentence = sc.nextLine();
        printFrequency(sentence);
    }
}