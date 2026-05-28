package main;

public class WordChecker {
    public static int score = 0;
    public static int lives = 0;

    public static boolean checkWord(String userInput, String correctWord) {
        if (userInput.toLowerCase().equals(correctWord.toLowerCase())) {
            score++;
            return true;
        } else {
            lives--;
            return false;
        }
    }

    public static int getScore() {
        return score;
    }

    public static int getLives() {
        return lives;
    }
}