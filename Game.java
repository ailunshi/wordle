import java.util.Scanner;
import java.util.HashMap;

public class Game {
    private boolean gameState = true;

    public void newGame() {
        String word = "HAPPY";
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to a game of wordle!");
        System.out.println("A five letter word has been set.");
        
        while (gameState) {
            System.out.println("Please guess the word");
            String guess = input.nextLine();

            while (guess.length() != 5) {
                System.out.println("The guess must be a 5 letter word.");
                System.out.println("Please try again.");
                guess = input.nextLine();
            }

            // call compare() method
            char[] resultArr = compare(word, guess);
            String response = new String(resultArr);
            
            if (response.equals("GGGGG")) {
                // if it's right, update gameState
                gameState = false;
            } else {
                System.out.println(response);
                System.out.println("That's incorrect. Please guess again.");
            }
        }
        
        input.close();
        System.out.println("That's the correct word. Well done!");
    }
    
    /* Method for comparing the word vs the guess
     * returns comparison response
     */
    private static char[] compare(String word, String guess) {
        char[] result = new char[5];
        HashMap<Character, Integer> characterMap = new HashMap<>();
        guess = guess.toUpperCase();
        char[] wordArr = word.toCharArray();
        char[] guessArr = guess.toCharArray();
        
        for (char c : wordArr) {
            if (characterMap.containsKey(c)) {
                characterMap.put(c, characterMap.get(c) + 1);
            } else {
                characterMap.put(c, 1);
            }
        }

        // check exactly correct items
        for (int i = 0; i < 5; i++) {
            if (wordArr[i] == guessArr[i]) {
                result[i] = 'G';
                characterMap.replace(wordArr[i], characterMap.get(wordArr[i]) - 1);
        }
    }
        
        // check wrong place and unused letters
        for (int i = 0; i < 5; i++) {
            if (result[i] != 0) {
                continue;
            } else if (characterMap.containsKey(guessArr[i]) && characterMap.get(guessArr[i]) != 0) {
                // letter in wrong place
                result[i] = 'Y';
                characterMap.replace(guessArr[i], characterMap.get(guessArr[i]) - 1);
            } else {
                // letter is not used
                result[i] = 'X';
            }
        }

        return result;
    }
}
