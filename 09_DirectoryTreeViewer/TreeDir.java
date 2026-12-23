package L06;

import java.io.File;
import java.util.Scanner;

public class TreeDir {

    // ANSI escape codes for colored output
    public static final String RESET = "\u001B[0m";
    public static final String BLUE = "\u001B[34m";    // For directories
    public static final String GREEN = "\u001B[32m";   // For files

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Recursive Directory Tree Viewer!");
        System.out.println("Enter a directory path to explore, or type 'exit' to quit.");

        while (true) {
            System.out.print("\nStarting directory: ");
            String path = scanner.nextLine().trim();

            // 用户输入退出指令
            if (path.equalsIgnoreCase("exit") || path.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye! 🌸");
                break;
            }

            File base = new File(path);
            if (!base.exists()) {
                System.out.println("⚠️ The specified path does not exist.");
                continue;
            }

            System.out.println("\nDirectory tree for: " + path);
            printTree(base, 0);
        }

        scanner.close();
    }

    // Recursive function to print directory tree
    public static void printTree(File file, int indentLevel) {
        if (file == null) return;

        printIndent(indentLevel);
        if (file.isDirectory()) {
            System.out.println(BLUE + file.getName() + RESET);
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    printTree(child, indentLevel + 1);
                }
            }
        } else {
            System.out.println(GREEN + file.getName() + RESET);
        }
    }

    // Helper method to print indentation
    public static void printIndent(int indentLevel) {
        for (int i = 0; i < indentLevel; i++) {
            System.out.print("   ");
        }
    }
}

