/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainstart;
import java.util.Random;
/**
 *
 * @author RC_Student_lab
 */
// This class stores a list of valid words and provides functionality, to select a random word and validate user guesses.

public class WordBank {
// Array of valid 5-letter words
private String[] words = {"apple", "grape", "brick", "flame", "crane", "spear", "track", "light", "plant", "smile",
        "dream", "cloud", "brave", "stone", "chill", "ghost", "climb", "beach", "frost", "laugh",
        "blaze", "swing", "glide", "pride", "shine", "spice", "flock", "crisp", "drift", "scoop",
        "blink", "shelf", "grind", "slope", "wrist", "scent", "flute", "sugar", "spoon", "brush",
        "creep", "sweat", "punch", "sneak", "whale", "sword", "crack", "snipe", "sling", "flair",
        "blush", "grasp", "charm", "flank", "siren", "snipe", "trick", "slate", "steal", "least",
        "crush", "stare", "flame", "grill", "smoke", "shine", "scoop", "sweep", "slope", "snipe",
        "plant", "grape", "crane", "brick", "flock", "spear", "light", "smile", "dream", "cloud",
        "brave", "stone", "chill", "ghost", "climb", "beach", "frost", "laugh", "blaze", "swing",
        "glide", "pride", "spice", "crisp", "drift", "shelf", "grind", "wrist", "scent", "flute"};
// Returns a random word from the list
    public String getRandomWord() {
        Random rand = new Random();
        return words[rand.nextInt(words.length)];
    }

    // Checks if a given word exists in the word list
    public boolean isValidWord(String word) {
        for (String w : words) {
            if (w.equalsIgnoreCase(word)) return true;
        }
        return false;
    }
}

