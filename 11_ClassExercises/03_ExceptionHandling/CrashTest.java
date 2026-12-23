package C03;

import java.util.InputMismatchException;

import java.util.Scanner;

public class CrashTest {
	static Scanner input = new Scanner(System.in);
	
	public static int shouldICrash() {
		System.out.print("enter");
		int a = input.nextInt();
		return 11/a;
	}
	
	public static void finalCrash() {
		try {
			shouldICrash();
			System.out.println("I never crashed");
		} catch (ArithmeticException e) {
			System.out.println("crashed by dividing by zero");
		} catch (InputMismatchException e) {
			System.out.println("crashed from bad input");
		} finally {
			System.out.println("This line always will be printed");
		}
	}
	
	public static void main(String[] args) {
		finalCrash();
	}
	
}
