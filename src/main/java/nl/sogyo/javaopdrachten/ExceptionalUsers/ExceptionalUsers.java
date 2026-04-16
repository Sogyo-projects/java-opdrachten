package nl.sogyo.javaopdrachten.ExceptionalUsers;

import java.util.Scanner;
import java.util.regex.Matcher;

import java.util.regex.Pattern;

public class ExceptionalUsers{
    static Scanner scanner = new Scanner(System.in);
    static String username,password;

    public static void main(String[] args){
        System.out.print("Enter username: ");
        username = input();
        System.out.print("Enter password: ");

        System.out.println(validationWithoutException(username));
        //validationWithException(username);
    }

    static String input(){
        return scanner.nextLine();
    }

    static void validationWithException(String username){
        String password = input();
        try {
            if(checkPasswordCondition(password)) {System.out.println("Registered user " + username);}
            else {
                throw new IllegalArgumentException("Password does not meet requirements.");
            }
        }
        catch (IllegalArgumentException e) {
            System.err.println("Invalid password.");
            e.printStackTrace();
        }
    }

    static String validationWithoutException(String username){
        String password = input();
        if(checkPasswordCondition(password)) {return "Registered user " + username;}
            else {
                System.out.print("Password does not need requirements. Enter a new password: ");
                return validationWithoutException(username);
            }
    }

    static boolean checkPasswordCondition(String password) {
        final String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).+$";
        final Pattern pattern = Pattern.compile(regex);

        Matcher matcher = pattern.matcher(password);
        return matcher.find();
    }
}