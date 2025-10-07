package com.pluralsight;

import java.util.Random;
import java.util.Scanner;

public class FamousQuotes {

    // Create an array of strings to store 10 quotes
    public static String[] stringArr = new String[10];

    // create a random object
    public static Random random = new Random();

    public static void main(String[] args) {

        // create a scanner for user input
        Scanner input = new Scanner(System.in);

        // this loop will run until the user chooses to not see another quote
        while (true) {
            try {
                // Add 10 of your favorite quotes to the array,
                // \033[3m begins italics format on supported consoles
                // \033m[0m resets formating
                stringArr[0] = "\033[3m\"Life is 10% what happens to you and 90% how you react to it.\" - Charles R. Swindoll\033[0m";
                stringArr[1] = "\033[3m\"The greatest glory in living lies not in never falling, but in rising every time we fall.\" - Nelson Mandela\033[0m";
                stringArr[2] = "\033[3m\"The way to get started is to quit talking and begin doing.\" - Walt Disney\033[0m";
                stringArr[3] = "\033[3m\"A journey of a thousand miles begins with a single step.\" - Lao Tzu\033[0m";
                stringArr[4] = "\033[3m\"Do or do not; there is no try.\" - Yoda\033[0m";
                stringArr[5] = "\033[3m\"The only impossible journey is the one you never begin.\" - Arthur Ashe\033[0m";
                stringArr[6] = "\033[3m\"It always seems impossible until it's done.\" - Nelson Mandela\033[0m";
                stringArr[7] = "\033[3m\"Be yourself; everyone else is already taken.\" - Oscar Wilde\033[0m";
                stringArr[8] = "\033[3m\"Education is the most powerful weapon which you can use to change the world.\" - Nelson Mandela\033[0m";
                stringArr[9] = "\033[3m\"The future belongs to those who believe in the beauty of their dreams.\" - Eleanor Roosevelt\033[0m";

                // Prompt user for selection
                System.out.println("Select a number from 1-10");
                System.out.println("Or enter 'r' for random");
                String select = input.nextLine();


                if (select.equalsIgnoreCase("r") || select.equalsIgnoreCase("random")) {

                    // print out a quote using random to select an integer from 0-9
                    System.out.println(stringArr[random.nextInt(9)]);

                } else {
                    // parse the selection for a number  and print the selected quote
                    int numSelect = Integer.parseInt(select);

                    // Print out quote based on selection
                    System.out.println(stringArr[numSelect - 1]);

                }

                // prompt for another input and get the first char in the response (y or n)
                System.out.print("Do you want to see another quote?(y/n) ");
                String s = input.nextLine();
                char charSelect = s.toLowerCase().charAt(0);

                switch (charSelect) {
                    case 'y':
                        continue;
                    case 'n':
                        return;
                    default:
                        throw new IllegalArgumentException();

                }

            } catch (Exception e) {
                System.out.println("Invalid input!");
            }

        }
    }

}
