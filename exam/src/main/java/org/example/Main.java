package org.example;
import java.util.Scanner;
import java.util.*;


import java.text.DecimalFormat;

    public class Main {

        // Hospital Operations Data from the table: 2 years (rows) x 3 quarters (columns)
        private static final int[][] OPERATIONS_DATA = {
                // Quarter 1, Quarter 2, Quarter 3
                {320, 175, 380}, // Year 1
                {210, 125, 360}  // Year 2
        };

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Operations operationsCalc = new Operations();
            int choice = -1;
            // Used for formatting the average output as shown in the sample screenshot (361.67)
            DecimalFormat df = new DecimalFormat("#.00");

            System.out.println("--- HOSPITAL OPERATIONS APPLICATION ---");

            // Loop to continuously display the menu until the user exits
            while (choice != 0) {
                displayMenu();
                System.out.print("Please enter the operation result to display: ");

                // Validate input
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    processChoice(choice, operationsCalc, df);
                } else {
                    System.out.println("\n--- Invalid input. Please enter a number (1-4 or 0 to exit). ---\n");
                    scanner.next(); // Consume the invalid input
                }
                System.out.println("----------------------------------------");
            }

            System.out.println("Application Terminated. Goodbye!");
            scanner.close();
        }

        private static void displayMenu() {
            System.out.println("1) Total Operations");
            System.out.println("2) Average Operations");
            System.out.println("3) Max Operations");
            System.out.println("4) Min Operations");
            System.out.println("0) Exit");
        }

        private static void processChoice(int choice, Operations operationsCalc, DecimalFormat df) {
            System.out.println("\nHOSPITAL OPERATIONS APPLICATION");
            switch (choice) {
                case 1:
                    // Total Operations (Expected: 320+175+380+210+125+360 = 1570)
                    int total = operationsCalc.TotalOperations(OPERATIONS_DATA);
                    System.out.println("Total Operations: " + total);
                    break;
                case 2:
                    // Average Operations (Expected: 1570 / 6 = 261.666... -> 261.67)
                    double average = operationsCalc.AverageOperations(OPERATIONS_DATA);
                    System.out.println("Average Operations: " + df.format(average));
                    break;
                case 3:
                    // Max Operations (Expected: 380)
                    int max = operationsCalc.MaxOperations(OPERATIONS_DATA);
                    System.out.println("Max Operations: " + max);
                    break;
                case 4:
                    // Min Operations (Expected: 125)
                    int min = operationsCalc.MinOperations(OPERATIONS_DATA);
                    System.out.println("Min Operations: " + min);
                    break;
                case 0:
                    // Exit case handled by the main while loop
                    break;
                default:
                    System.out.println("Invalid selection. Please choose 1, 2, 3, 4, or 0.");
            }
        }
    }







