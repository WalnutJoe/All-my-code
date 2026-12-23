package C06;

public class Fib {
	
	public static long memoization[] = new long[64];
	
	public static long fib(int n) {
		//fib[3] = fib[2] + fib[1]
		//fib[0] = 1, fib [1] = 1
		if (n < 2) return 1;
		
		return fib(n-1) + fib(n-2);
	}
	public static long memoFib(int n) {
		if (n < 2) return 1;
		if (memoization[n] > 0) return memoization[n];
		
		return memoization[n] + memoization[n-1];
	}
	public static void main(String[] args) {
		int n = 40;
		long start = System.nanoTime();
		System.out.println(fib(n));
		long end = System.nanoTime();
		System.out.println("Normal fib took " + (end-start));
		
		start = System.nanoTime();
		System.out.println(memoFib(n));
		end = System.nanoTime();
		System.out.println("Memo fib took " + (end-start));
	}
}
