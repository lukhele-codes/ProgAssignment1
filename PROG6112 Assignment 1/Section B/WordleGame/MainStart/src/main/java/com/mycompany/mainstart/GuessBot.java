/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainstart;

/**
 *
 * @author RC_Student_lab
 */
public class GuessBot {
public String evaluateGuess(String guess,String target){
StringBuilder feedback = new StringBuilder();
guess = guess.toLowerCase();
target = target.toLowerCase();

//Loop through eacch character
for(int i = 0; i < guess.length(); i++){
char g = guess.charAt(i);
    // Correct letter in correct position
  if (g == target.charAt(i)) {
                feedback.append(g); 
            } else {
      // Incorrect or misplaced letter
                feedback.append('?'); 
            }
        }

        return feedback.toString();
    }
}

