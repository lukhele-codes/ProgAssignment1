/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainmenu;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Series {
 // Creating an array to store series
 private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Method to capture the series 
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("********************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        int age = 0;
        boolean validAge = false;
        while (!validAge) {
            System.out.print("Enter the series age restriction: ");
            String ageInput = scanner.nextLine();
            try {
                age = Integer.parseInt(ageInput);
                if (age >= 2 && age <= 18) {
                    validAge = true;
                } else {
                    System.out.println("You have entered an incorrect age!!!");
                    System.out.print("Please re-enter the series age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect age!!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }

        System.out.print("Enter the number of episodes: ");
        int episodes = Integer.parseInt(scanner.nextLine());

        SeriesModel newSeries = new SeriesModel();
        newSeries.SeriesId = id;
        newSeries.SeriesName = name;
        newSeries.SeriesAgeRestriction = age;
        newSeries.SeriesNumberOfEpisodes = episodes;

        seriesList.add(newSeries);

        System.out.println("Series captured successfully!!!");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        scanner.nextLine(); // pause before returning
    }

    // Method to search for a series
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String searchId = scanner.nextLine();

        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(searchId)) {
                System.out.println("------------------");
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAgeRestriction);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                System.out.println("-----------------------");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("-------------------");
            System.out.println("Series with Series Id: " + searchId + " was not found!");
            System.out.println("-------------------");
        }

        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        scanner.nextLine();
    }

    // Method to update series information 
    public void UpdateSeries() {
        System.out.print("Enter the series id to be updated: ");
        String updateId = scanner.nextLine();

        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(updateId)) {
                System.out.print("Enter the series name: ");
                series.SeriesName = scanner.nextLine();

                int age = 0;
                boolean validAge = false;
                while (!validAge) {
                    System.out.print("Enter the series age restriction: ");
                    String ageInput = scanner.nextLine();
                    try {
                        age = Integer.parseInt(ageInput);
                        if (age >= 2 && age <= 18) {
                            validAge = true;
                        } else {
                            System.out.println("You have entered an incorrect age!!!");
                            System.out.print("Please re-enter the series age >> ");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered an incorrect age!!!");
                        System.out.print("Please re-enter the series age >> ");
                    }
                }
                series.SeriesAgeRestriction = age;

                System.out.print("Enter the number of episodes: ");
                series.SeriesNumberOfEpisodes = Integer.parseInt(scanner.nextLine());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with Series Id: " + updateId + " was not found!");
        }

        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        scanner.nextLine();
    }

    // Method to delete a series 
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String deleteId = scanner.nextLine();

        SeriesModel toDelete = null;
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(deleteId)) {
                System.out.println("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete.");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    toDelete = series;
                }
                break;
            }
        }

        if (toDelete != null) {
            seriesList.remove(toDelete);
            System.out.println("-------------------------------------");
            System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
            System.out.println("--------------------------------------");
        } else {
            System.out.println("Series with Series Id: " + deleteId + " was not found!");
        }

        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        scanner.nextLine();
    }

    // Method to print a series report
    public void SeriesReport() {
        System.out.println("SERIES REPORT");
        int count = 1;
        for (SeriesModel series : seriesList) {
            System.out.println("-------------------------");
            System.out.println("Series " + count);
            System.out.println("SERIES ID: " + series.SeriesId);
            System.out.println("SERIES NAME: " + series.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAgeRestriction);
            System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
            System.out.println("----------------------------");
            count++;
        }

        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        scanner.nextLine();
    }

    // Method to exit application
    public void ExitSeriesApplication() {
        System.out.println("Exiting application...");
    }    
    
}
