package C03;

import java.util.Scanner;

public class GreekTest {
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		GreekTest test = new GreekTest();
		System.out.print("Enter 1-4");
		int n = input.nextInt();
		
		try {
			test.alpha(n);
		} catch (GreekException e) {
			System.out.print("Exception caught in main: " + e.getMessage());
		}
		input.close();
	}
	
	
	public void alpha(int n) throws GreekException {
		if (n == 1)
			throw new GreekException("Alpha failed", '\u03B1');
		beta(n);
		System.out.println("Alpha \u03B1 (uppercase \u0391)");
	}
	
	public void beta(int n) throws GreekException {
		if (n == 2)
			throw new GreekException("beta failed", '\u03B2');
		try {
			gamma(n);
		} catch (GreekException e) {
			System.out.println("failed at " + e.getLetter());
		} finally {
			System.out.println("Beta \u03B2 (uppercase \u0392)");
		}
	}
	
	public void gamma(int n) throws GreekException {
		if (n == 3)
			throw new GreekException("gamma failed", '\u03B3');
		delta(n);
		System.out.println("Gamma \u03B3 (uppercase \u0393)");
	}
	
	public void delta(int n) throws GreekException {
		if (n == 4)
			throw new GreekException("delta failed", '\u03B4');
		System.out.println("Delta \u03B4 (uppercase \u0394)");
	}
	
}
