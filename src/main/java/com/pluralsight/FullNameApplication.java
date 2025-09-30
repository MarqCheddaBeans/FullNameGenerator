package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {

    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);

        System.out.println("What is your first name? ");
        String firstName = myScanner.nextLine();

        System.out.println("What is your middle name? ");
        String middleName = myScanner.nextLine();

        System.out.println("What is your last name? ");
        String lastName = myScanner.nextLine();

        System.out.println("What is your prefix? ");
        String prefix = myScanner.nextLine();


    }
}
