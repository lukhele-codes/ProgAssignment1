/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainstart;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class WordleGame extends Game {
private WordBank wordbank;
private GuessBot evaluator;
private String targetword;
private final int maxAttempts = 6;

//Constructor initializes game components
public WordleGame(){
wordbank = new WordBank();
evaluator = new GuessBot();
targetword = wordbank.getRandomWord();
}
  // Main game loop
   public void play() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Welcome to Wordle!");
    System.out.println("Guess the 5-letter word. You have " + maxAttempts + " attempts.");

    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
        System.out.print("Attempt " + attempt + ": ");
        String guess = scanner.nextLine().toLowerCase();

        if (guess.length() != 5) {
            System.out.println(" Invalid input chief . Please enter a 5-letter word.");
            continue;
        }

        if (!wordbank.isValidWord(guess)) {
            System.out.println("Ah mara K️ the word is not in the dictionary list. I will provide you with a hint though.");
        }

        String feedback = evaluator.evaluateGuess(guess, targetword);
        System.out.println("Hint: " + feedback);

        if (guess.equals(targetword)) {
            System.out.println("YEBOO! You guessed it! The word was: " + targetword);
            return;
        }
    }

    // This line ensures the correct word is shown after all attempts
    System.out.println("Boo Hoo ! You've used all attempts. The correct word was: " + targetword);
   }
}


