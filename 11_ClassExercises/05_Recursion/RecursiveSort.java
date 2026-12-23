package C06;

public class RecursiveSort {
	public static void qsort(int[] arr) {
		qsort(arr, 0, arr.length);
	}
	
	private static void qsort(int[] arr, int start, int end) {
		if (start >= end) return;
		
		int pivot = arr[start];
		int pivotIndex = start;
		for (int i = start+1; i < end; ++i) {
			if (pivot > arr[i]) {
				int temp = arr[pivotIndex+1];
				arr[pivotIndex+1] = arr[i];
				arr[i] = temp;
				//temp = arr[pivotIndex+1];
				//不需要啦！
				arr[pivotIndex] = arr[pivotIndex+1];
				arr[pivotIndex+1] = pivot;
				pivotIndex++;
			}
		}
		qsort(arr, start, pivotIndex);
		qsort(arr, pivotIndex+1, end);
		
	}
}
