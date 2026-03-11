package exercise3;
import java.util.Scanner;

public class TextStatistics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your text (type 'END' in a new line to finish):");

        StringBuilder text = new StringBuilder();
        String line;

        int lineCount = 0;

        // Read multiple lines until user types END
        while (true) {
            line = sc.nextLine();
            if (line.equals("END")) {
                break;
            }
            text.append(line).append("\n");
            lineCount++;
        }

        String fullText = text.toString();

        // Count characters (excluding the ending newline)
        int charCount = fullText.length();

        // Split by whitespace to count words
        String[] words = fullText.trim().split("\\s+");
        int wordCount = (fullText.trim().isEmpty()) ? 0 : words.length;

        // Display results
        System.out.println("\n--- Text Statistics ---");
        System.out.println("Number of lines: " + lineCount);
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of characters: " + charCount);

        sc.close();
    }
}
