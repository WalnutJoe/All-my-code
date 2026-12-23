package L02;

import java.util.Scanner;

public class asd {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String password;
		do {
			System.out.print("Enter a valid passord: ");
			password = scanner.nextLine();
		} while (isValid(password) == false);
		System.out.println("Password is valid!");
	}

	public static boolean isValid(String s) {
		if (s.length() < 8) {
			System.out.println("Password length must be at least 8 characters.");
			return false;
		}
		if (containsWhitespace(s)) {
			System.out.println("Password cannot contain whitespace characters.");
			return false;
		}
		if (countUpperCase(s) < 2) {
			System.out.println("Password must contain at least 2 uppercase letters.");
			return false;
		}
		if (countLowerCase(s) < 2) {
			System.out.println("Password must contain at least 2 lowercase letters.");
			return false;
		}
		if (hasDigit(s) == false) {
			System.out.println("Password must contain at least 1 digit.");
			return false;
		}
		if (countSpecialChar(s) < 1) {
			System.out.println("Password must contain at least 1 special character.");
			return false;
		}
		if (containsPassword(s)) {
			System.out.println("Password cannot contain the word 'password'.");
			return false;
		}
		return true;
	}

	public static int countUpperCase(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char letter = s.charAt(i);
			if ('A' <= letter && letter <= 'Z')
				count++;
		}
		return count;
	}

	public static int countLowerCase(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char letter = s.charAt(i);
			if ('a' <= letter && letter <= 'z')
				count++;
		}
		return count;
	}

	public static boolean containsWhitespace(String s) {
		for (int i = 0; i < s.length(); i++) {
			char letter = s.charAt(i);
			if (Character.isWhitespace(letter))
				return true;
			// if (letter == ' ' || letter == '\n' || letter == '\t')
			// return true;
		}
		return false;
	}

	public static int countSpecialChar(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (Character.isLetter(c) == false && Character.isDigit(c) == false)
				count++;
			// if (Character.isLetter(c) || Character.isDigit(c))
			// ;
			// else
			// count++;
		}
		return count;
	}

	public static boolean hasDigit(String s) {
		for (int i = 0; i < s.length(); i++) {
			char num = s.charAt(i);
			if ('0' <= num && num <= '9')
				return true;
		}
		return false;
	}
	
	public static boolean containsPassword(String s) {
		s = s.toLowerCase();
		if (s.contains("password") || s.contains("drowssap"))
			return true;
		return false;
	}
}