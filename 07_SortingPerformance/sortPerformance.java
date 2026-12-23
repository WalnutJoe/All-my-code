package L09;

import java.util.*;

public class sortPerformance {

    public static void main(String[] args) {
        int[] sizes = {10, 100, 1000, 10000}; //生成一个包含四种数据规模的数组
        Random rand = new Random(); //创建一个叫做rand的random

        System.out.printf("%-10s%16s%16s%16s\n", "Test", "InsertionSort", "QuickSort", "CountingSort"); //打印表头，向左对其10像素，向右对齐16像素*3然后换行

        for (int size : sizes) { //遍历整个数据规模
            int[] original = new int[size]; //创建一个长度为本次数据规模的新数组
            for (int i = 0; i < size; i++) { //使用0-255的随机整数填满数组
                original[i] = rand.nextInt(256); // 0 到 255 的随机整数
            }

            // 为每种排序算法复制原始数组
            int[] insertionArray = Arrays.copyOf(original, original.length);
            int[] quickArray = Arrays.copyOf(original, original.length);
            int[] countingArray = Arrays.copyOf(original, original.length);

            // Insertion Sort O(n²)
            long start = System.nanoTime(); //nanotime开始计时
            insertionSort(insertionArray); //跑一遍
            long end = System.nanoTime(); //停止计时
            long timeInsertion = end - start; //保存计时，纳秒

            // Quick Sort O(n log n)
            start = System.nanoTime();
            quickSort(quickArray, 0, quickArray.length - 1);
            end = System.nanoTime();
            long timeQuick = end - start;

            // Counting Sort O(n)
            start = System.nanoTime();
            countingSort(countingArray);
            end = System.nanoTime();
            long timeCounting = end - start;

            // 输出一行结果，转回去继续遍历
            System.out.printf("%-10d%16d%16d%16d\n", size, timeInsertion, timeQuick, timeCounting);
        }
    }

    // O(n²) Insertion Sort 实现
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            //总的来说，这一段是从第二个元素开始，逐步将元素插入到它左边的有序区间，若当前元素比前一个小，则向前移动直到遇到大的
            // 将大于 key 的元素向右移动一位
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    
    // O(n log n) Quick Sort 实现
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high); // 使用partition方法找到枢轴
            quickSort(arr, low, pivotIndex - 1); // 排序左边，调用自己一直排序
            quickSort(arr, pivotIndex + 1, high); // 排序右边，同理
        }
    }

    // Quick Sort 的 partition 方法
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // 使用最后一个元素作为枢轴
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j); // 交换小于等于枢轴的元素
            }
        }

        swap(arr, i + 1, high); // 将枢轴放到正确位置
        return i + 1;
    }

    // 交换两个元素
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    
    // O(n) Counting Sort 实现，适用于值域已知的整数排序
    //最简单的做法，建立一个长度为256的数组，遍历来统计每个数字的出现频率，最后重新排序
    public static void countingSort(int[] arr) {
        int[] count = new int[256]; // 0-255 的值域

        // 统计每个数出现的次数
        for (int num : arr) {
            count[num]++;
        }

        // 还原排序好的数组
        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[index++] = i;
                count[i]--;
            }
        }
    }
}

