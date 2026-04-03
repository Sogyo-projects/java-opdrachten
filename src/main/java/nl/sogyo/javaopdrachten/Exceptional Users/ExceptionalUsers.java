package nl.sogyo.javaopdrachten.ExceptionalUsers;

import java.util.Scanner;
import java.util.regex.Matcher;

import java.util.regex.Pattern;

public class ExceptionalUsers{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String username,password;

        System.out.print("Enter username: ");
        username = scanner.nextLine();
        System.out.print("Enter password: ");
        password = scanner.nextLine();

        // To do
    }

    static void validation(String username, String password){
        if (password = condition){
            if (checkUserRegistration(username)) { System.out.println("Registered user " + username); }
        }
    }

    boolean checkPasswordCondition(String password) {
        final String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).+$"
        final Pattern pattern = Pattern.compile(regex);

        Matcher matcher = pattern.matcher;
        return matcher.find();
    }
}