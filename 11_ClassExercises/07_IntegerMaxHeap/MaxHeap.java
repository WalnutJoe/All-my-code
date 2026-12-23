package C08;
import java.util.Arrays;

public class MaxHeap {

	public int[] data;
	public int capacity;
	public int size;
	
	public MaxHeap(int capacity) {
		data = new int[capacity];
		this.capacity = capacity;
		size = 0;
	}
	
	public int getParent(int index) {
		return (index-1)/2;
	}
	
	public void addItem(int item) {
		if (size == capacity) {
			System.out.println("TODO - scaling heap");
		}
		data[size] = item;
		int index = size; 
		size++;
		int parent = getParent(index);
		while (data[index] > data[parent]) {
			if (index == 0) break;
			data[index] = data[parent];
			data[parent] = item;
			index = parent;
			parent = getParent(index);
		}
	}
	
	public int removeRoot() {
		int rootValue = data[0];

		size--;
		if (size <= 0) return rootValue;

		int replacement = data[size];
		int index = 0;
		int swapIndex = -1;
		while (index != swapIndex) {
			data [index] = replacement;
			swapIndex = index;
			int leftIndex = index*2+1;
			int rightIndex = index*2+2;
			if (leftIndex <= size) {
				// has at least a left node
				if (rightIndex <= size) {
					// has both left and right
					if (data[leftIndex]>data[rightIndex]) {
						if (data[leftIndex] > replacement) {
							swapIndex = leftIndex;
						} 					
					} else {
						if (data[rightIndex] > replacement) {
							swapIndex = rightIndex;
						} 
					}
				} else {
					// only have left
					if (data[leftIndex] > replacement) {
						swapIndex = leftIndex;
					} 
				}
			}
			data[index] = data[swapIndex];
			data[swapIndex] = replacement;
			int temp = swapIndex;
			swapIndex = index;
			index = temp;			
		}
		return rootValue;
	}
	
	@Override
	public String toString() {
		return Arrays.toString(data);
	}
	
	public static void main(String[] args) {
		MaxHeap heap = new MaxHeap(16);
		for (int i = 0; i < 10; ++i) {
			heap.addItem(i);
			System.out.println(heap);
		}
		while (heap.size > 0) {
			System.out.println("Removing " + heap.removeRoot());
			System.out.println(heap);			
		}
		

	}

}
