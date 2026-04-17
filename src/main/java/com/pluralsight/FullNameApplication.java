package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter your name");

        System.out.println("First name: ");
        String firstName = input.nextLine().trim();
        System.out.println(firstName);


        System.out.println(" Middle name: ");
        String middleName = input.nextLine().trim();
        System.out.println(middleName);

        System.out.println("Last name: ");
        String lastName = input.nextLine().trim();
        System.out.println(lastName);

        System.out.println("Suffix: ");
        String suffix = input.nextLine().trim();
        System.out.println(suffix);


        String fullName = firstName;
        if (!middleName.isEmpty()) {
            fullName += " " + middleName;
        }

        fullName += " " + lastName;

        if (!suffix.isEmpty()) {
            fullName += " " + suffix;
        }
        System.out.println(fullName);


//        Glen Williams
//        Glen C. Williams
//        Glen Williams, PhD
////        Glen C. Williams, PhD
////
//
//


    }
}
