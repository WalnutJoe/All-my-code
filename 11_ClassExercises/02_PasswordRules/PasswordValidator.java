package L02_;

import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;

        do {
            System.out.print("Password: ");
            password = scanner.nextLine();
        } while (!isValid(password));

        System.out.println("password is valid");
    }

    public static boolean isValid(String s) {
        boolean valid = true;

        if (!isLongEnough(s)) {
            System.out.println("password must be greater than 8 characters");
            valid = false;
        }
        if (!isAlphaNumeric(s)) {
            System.out.println("password can only contain alpha numeric characters");
            valid = false;
        }
        if (!hasUpperCase(s)) {
            System.out.println("password must contain at least one uppercase character");
            valid = false;
        }
        if (!hasLowerCase(s)) {
            System.out.println("password must contain at least one lowercase character");
            valid = false;
        }
        if (!hasDigit(s)) {
            System.out.println("password must contain at least one numeric character");
            valid = false;
        }
        if (containsPassword(s)) {
            System.out.println("password cannot contain the word ‘password’");
            valid = false;
        }

        return valid;
    }

    public static boolean isLongEnough(String s) {
        return s.length() >= 8;
    }

    public static boolean isAlphaNumeric(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }
        }
        return true;
    }

    public static boolean hasUpperCase(String s) {
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasLowerCase(String s) {
        for (char c : s.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasDigit(String s) {
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsPassword(String s) {
        String lower = s.toLowerCase();
        return lower.contains("password") || lower.contains("drowssap");
    }
}
