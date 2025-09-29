package com.pluralsight;
import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter your first name: ");
        String firstName = myScanner.nextLine().trim();

        System.out.println("Enter your middle name: ");
        String middleName = myScanner.nextLine().trim();

        System.out.println("Enter your last name: ");
        String lastName = myScanner.nextLine().trim();

        System.out.println("Enter your suffix: ");
        String suffixName = myScanner.nextLine().trim();

        String fullName = "";
        String formattedMiddleName = middleName.isEmpty() ? "" : middleName.charAt(0) + ".";

        if (middleName.isEmpty() && suffixName.isEmpty()) {
            fullName = firstName + " " + lastName;
        } else if (middleName.isEmpty()) {
            fullName = firstName + " " + lastName + ", " + suffixName;
        } else if (suffixName.isEmpty()) {
            fullName = firstName + " " + formattedMiddleName + " " + lastName;
        } else {
            fullName = firstName + " " + formattedMiddleName + " " + lastName + ", " + suffixName;
        }

        System.out.println("Full name: " + fullName);
    }
}
