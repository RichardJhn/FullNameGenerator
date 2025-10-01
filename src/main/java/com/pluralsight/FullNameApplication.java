package com.pluralsight;
import java.util.Scanner;
public class FullNameApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //asking for information
        String firstName = firstName();
        String middleName = middleName();
        String lastName = lastName();
        String suffix = suffix();

        //displaying results
        String fullName = firstName;
        if (!middleName.isEmpty()) {
            fullName += " " + middleName;
        }
        fullName += ". " + lastName;
        if(!suffix.isEmpty()){
            fullName += ", " + suffix;
        }


        //Output the information
        System.out.printf("Full name: %s%n", fullName);
    }
    private static String firstName(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your first name?: ");
        return scanner.nextLine().trim();
    }
    private static String middleName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your middle name?: ");
        return scanner.nextLine().trim();
    }
    private static String lastName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your last name?: ");
        return scanner.nextLine().trim();
    }
    private static String suffix() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your suffix?: ");
        return scanner.nextLine().trim();
    }
}
