package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {

    public static Scanner nameScanner = new Scanner(System.in);

    public static void main(String[] args) {

        //this is using System.out.print to display questions to user
        System.out.println("Please enter your name");
        System.out.print("What is your first name? ");

        //this is capturing the answer given for the first name question and storing in firstName variable
        String firstName = nameScanner.nextLine();


        System.out.print("What is your middle name? ");
        String middleName = nameScanner.nextLine();

        System.out.print("What is your last name? ");
        String lastName = nameScanner.nextLine();

        System.out.print("What is your prefix? ");
        String suffix = nameScanner.nextLine();

        String fullName = firstName;

       if(!middleName.isEmpty()) {
           fullName += " " + middleName;
       }

       fullName += " " + lastName;

       if(!suffix.isEmpty()){
           fullName += ", " + suffix;
       }

        System.out.println(fullName);




    }
}
