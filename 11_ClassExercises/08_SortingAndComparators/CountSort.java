package C09;

import java.util.Arrays;

public class CountSort {
	
	public static void sort(int[] data) {
		int[] counts = new int[11];
		for (int num : data) {
			counts[num]++;
		}
		
		int index = 0;
		for (int i = 1; i < 11; ++i) {
			for(int k = 0 ; k < counts[i]; k++) {
				//data[index++] = i;
				data[index] = i;
				index++;
			}
		}
	}
	
	public static void main(String[] args) {
		int[] test = new int[] {2, 6, 3, 1, 1, 3, 1, 1, 2, 5, 7, 8, 10, 2, 3};
		CountSort.sort(test);
		System.out.println(Arrays.toString(test));
	}
	
}
