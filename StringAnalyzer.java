import java.util.Scanner;
public class StringAnalyzer{

    public static String cleanSentence(String sentence){
        return sentence.trim();
    }

    public static int countSpaces(String sentence){
        sentence = cleanSentence(sentence);
        int count = 0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i) == ' '){
                count++;
            }
        }
        return count;
    }

    public static void analyzeSentence(String sentence){
        System.out.println("Original Sentence : "+ sentence);
        sentence = cleanSentence(sentence);
        System.out.println("Trimmed Sentence : "+ sentence);
        if(sentence.isEmpty()){
            System.out.println("String is empty");
            return;
        }
        System.out.println("Length : "+ sentence.length());
        System.out.println("Uppercase : "+ sentence.toUpperCase());
        System.out.println("Lowercase : "+ sentence.toLowerCase());
        System.out.println("First Character : "+sentence.charAt(0));
        System.out.println("Last Character : "+ sentence.charAt(sentence.length()-1));
        System.out.println("Contains \"Java\" : "+sentence.contains("Java"));
        System.out.println("Number of spaces : "+ countSpaces(sentence));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence");
        String sentence = sc.nextLine();

        analyzeSentence(sentence);

    }
}