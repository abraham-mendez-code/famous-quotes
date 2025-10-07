package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {

    // Create an array of strings to store 10 quotes
    public static String[] stringArr = new String[10];

    public static void main(String[] args) {

        // create a scanner for user input
        Scanner input = new Scanner(System.in);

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

            System.out.println("Select a number from 1-10");
            int selection = Integer.parseInt(input.nextLine());

            System.out.println(stringArr[selection - 1]);
        }
        catch (Exception e) {
            System.out.println("Your number was out of range!");
            e.printStackTrace();
        }

    }

}
