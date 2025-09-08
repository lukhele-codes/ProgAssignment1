/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainmenu;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class MainMenu {

    public static void main(String[] args) {
    Scanner menu= new Scanner(System.in);
    //Calling my methods from Series 
    Series seriesManager = new Series();
    
    System.out.println("Latest Series-2025");
    System.out.println("*********************");
    System.out.print("Enter (1) to launch menu or any other key to exit: ");
    
    String startChoice = menu.nextLine();
    
    //Options in the menu
    if (startChoice.equals("1")) {
    int menuChoice;
    do {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series information.");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
        System.out.print("Enter your choice: ");

                while (!menu.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number between 1 and 6.");
                    menu.next(); // Discard invalid input
                }

                menuChoice = menu.nextInt();
                menu.nextLine(); // 

                switch (menuChoice) {
                    case 1:
                        seriesManager.CaptureSeries();
                        break;
                    case 2:
                        seriesManager.SearchSeries();
                        break;
                    case 3:
                        seriesManager.UpdateSeries();
                        break;
                    case 4:
                        seriesManager.DeleteSeries();
                        break;
                    case 5:
                        seriesManager.SeriesReport();
                        break;
                    case 6:
                        seriesManager.ExitSeriesApplication();
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a valid option.");
                }

            } while (menuChoice != 6);
        } else {
            System.out.println("Application exited.");
        }

        menu.close();
    }
    }
//Used CoPilot to plan the structure of the app.
