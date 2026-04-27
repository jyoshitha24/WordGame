import java.util.*;

public class game {

    private static String[] words = {
            "animal", "happiness", "indefinite", "steady",
            "birthday", "computer", "science", "java"
    };

    private static String selectedWord;
    private static char[] guessedLetters;
    private static int rounds = 10;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Select random word
        Random random = new Random();
        selectedWord = words[random.nextInt(words.length)];

        // Initialize guessed letters
        guessedLetters = new char[selectedWord.length()];

        boolean play = true;

        do {
            showWord();
            char input = getInput();
            checkInput(input);

            if (isWordGuessed()) {
                System.out.println("\n Congrats! You won!");
                System.out.println("Word: " + selectedWord);
                play = false;
            } else if (rounds == 0) {
                System.out.println("\n Game Over!");
                System.out.println("Word was: " + selectedWord);
                play = false;
            }

        } while (play);

        scanner.close();
    }

    // Show word with blanks
    private static void showWord() {
        System.out.print("\nWord: ");
        for (char c : guessedLetters) {
            if (c == '\0') {
                System.out.print("- ");
            } else {
                System.out.print(c + " ");
            }
        }
        System.out.println("\nTries left: " + rounds);
    }

    // Get user input
    private static char getInput() {
        System.out.print("Enter a letter: ");
        return scanner.nextLine().charAt(0);
    }

    // Check input
    private static void checkInput(char letter) {
        boolean correct = false;

        for (int i = 0; i < selectedWord.length(); i++) {
            if (selectedWord.charAt(i) == letter) {
                guessedLetters[i] = letter;
                correct = true;
            }
        }

        if (!correct) {
            rounds--;
        }
    }

    // Check if word is fully guessed
    private static boolean isWordGuessed() {
        for (char c : guessedLetters) {
            if (c == '\0') return false;
        }
        return true;
    }
}