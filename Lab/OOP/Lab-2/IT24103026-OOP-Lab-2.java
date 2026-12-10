import java.util.Scanner;

public class WordArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String[] words = new String[5];
        
        System.out.println("Enter 5 words:");
        for (int i = 0; i < 5; i++) {
            words[i] = sc.nextLine();
        }
        
        String longestWord = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }
        
        int totalCharacters = 0;
        for (String word : words) {
            totalCharacters += word.length();
        }
        
        System.out.println("Words with even number of characters:");
        for (String word : words) {
            if (word.length() % 2 == 0) {
                System.out.println(word);
            }
        }

        System.out.println("Longest word: " + longestWord);
        System.out.println("Total number of characters in all words combined: " + totalCharacters);
        
        Scanner.close();
    }
}