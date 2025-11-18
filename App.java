import java.util.*;

/**
 * Lab2 — Oleksandr Pakulyak IO-33.
 * C3 = 3318%3 = 0 - StringBuilder 
 * C17 = 3318%3 = 3 - Пошук унікальних слів у питальних реченнях.
 */
public class App {

    private static final int DEFAULT_WORD_LENGTH = 4;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            StringBuilder text = getInputText(scanner);
            
            int targetLength = getTargetLength(scanner);

            System.out.println("\n--- Result ---");

            Set<String> uniqueWords = findWordsInQuestions(text, targetLength);

            if (uniqueWords.isEmpty()) {
                System.out.println("No words with lengh " + targetLength);
            } else {
                System.out.println("Found unique words: ");
                for (String word : uniqueWords) {
                    System.out.println("- " + word);
                }
            }

        } catch (Exception ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }

    /**
     * Reads input text from the user or uses a default example.
     */
    private static StringBuilder getInputText(Scanner scanner) {
        System.out.println("Enter text in one line and press Enter \n"
        + "or press Enter to use defult example");
        
        String line = scanner.nextLine();
        
        if (line.trim().isEmpty()) {
            String defaultText = "\"What is the weather today? " +
                                 "Will it rain, or will it snow? " +
                                 "This is a normal sentence. This one too! " +
                                 "Does the word 'rain' have 4 letters? " + 
                                 "Yes, it does.";

            System.out.println("[Defult example used]: \n" + defaultText);

            return new StringBuilder(defaultText);
        }
        
        return new StringBuilder(line);
    }

    /**
     * Reads the target word length.
     */
    private static int getTargetLength(Scanner scanner) {
        System.out.print("Enter word lenght: ");

        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value > 0 ? value : DEFAULT_WORD_LENGTH;
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Used: 4");
            return DEFAULT_WORD_LENGTH;
        }
    }

    /**
     * Splits text into sentences manually and searches in question sentences.
     */
    private static Set<String> findWordsInQuestions(StringBuilder text, int len) {
        Set<String> result = new LinkedHashSet<>();
        StringBuilder sentenceBuffer = new StringBuilder();
        
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            sentenceBuffer.append(c);
            
            if (c == '.' || c == '!' || c == '?') {
                if (isQuestion(sentenceBuffer)) {
                    extractAndAddWords(sentenceBuffer, len, result);
                }
                sentenceBuffer.setLength(0);
            }
        }
        return result;
    }

    /**
     * Checks whether a sentence ends with a question mark.
     */
    private static boolean isQuestion(StringBuilder sb) {
        for (int i = sb.length() - 1; i >= 0; i--) {
            char c = sb.charAt(i);
            if (!Character.isWhitespace(c)) {
                return c == '?';
            }
        }
        return false;
    }

    /**
     * Extracts all words of target length from a sentence.
     */
    private static void extractAndAddWords(StringBuilder sentence, int targetLen, Set<String> set) {
        StringBuilder word = new StringBuilder();
        
        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            
            if (Character.isLetter(c)) {
                word.append(c);
            } else {
                if (word.length() == targetLen) {
                    set.add(word.toString().toLowerCase());
                }
                word.setLength(0);
            }
        }
        if (word.length() == targetLen) {
            set.add(word.toString().toLowerCase());
        }
    }
}