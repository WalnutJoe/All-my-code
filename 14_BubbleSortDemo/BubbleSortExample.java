import java.util.Scanner;

public class BubbleSortExample {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the # of numbers to be sorted: ");
        int size = input.nextInt();
        System.out.println("Enter 1 for ints or 2 for doubles: ");
        int choice = input.nextInt();
        switch(choice){
            case 1:{
                int[] arr = new int[size];
                for (int i=0; i<size; i++){
                    System.out.println("Enter number: ");
                    arr[i] = input.nextInt();
                }
                bubbleSort(arr);
                break;
            } case 2: {
                double[] arr = new double[size];
                for (int i=0; i<size; i++){
                    System.out.println("Enter number: ");
                    arr[i] = input.nextDouble();
                }
                bubbleSort(arr);
            }
        }
    }
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        int temp;
        displayArray(arr);
        for (int i=0; i+1 < n; i++) {
            for (int j=0; j < n-1; j++) {
                if (arr[j] > arr[j+1]) {
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    displayArray(arr);
                }
            }
        }
    }
    public static void bubbleSort(double[] arr) {
        int n = arr.length;
        double temp;
        displayArray(arr);
        for (int i=0; i+1 < n; i++) {
            for (int j=0; j < n-1; j++) {
                if (arr[j] > arr[j+1]) {
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    displayArray(arr);
                }
            }
        }
    }
    public static void displayArray(int[] arr) {
        System.out.print(arr[0]);
        for (int i = 1; i < arr.length; i++){
            System.out.print(", " + arr[i]);
        }
        System.out.println();
    }
    public static void displayArray(double[] arr) {
        System.out.print(arr[0]);
        for (int i = 1; i < arr.length; i++){
            System.out.print(", " + arr[i]);
        }
        System.out.println();
    }
}