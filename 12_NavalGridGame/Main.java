
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int SIZE = 6;
        int[][] board = {
            {2,0,0,0,0,0},
            {2,0,0,0,3,0},
            {0,0,0,0,3,0},
            {0,0,0,0,3,0},
            {0,0,0,0,0,0},
            {0,0,4,4,4,4}
        };
        int patrolBoatLife = 2, destroyerLife = 3, battleShipLife = 4;
        int rounds = 0;
        char[][] guesses = new char[SIZE][SIZE];
        displayGuesses(guesses);
        
        while(patrolBoatLife !=0 || destroyerLife !=0 || battleShipLife !=0){
            System.out.println("Enter your guess (e.g. A1, c5)");
            String guess = input.nextLine().toUpperCase();
            if (guess.length() != 2 || guess.charAt(0) > 'F' || guess.charAt(0) < 'A' || guess.charAt(1) > '6' || guess.charAt(1) < '1'){
                System.out.println("Invalid input, try again!");
                continue;
            }
            int row = guess.charAt(0) - 'A';
            int col = guess.charAt(1) - '1';
            if (guesses[row][col] != 0){
                System.out.println("You already guessed it, try again!");
                continue;
            }
            if (board[row][col] == 0){
                System.out.println("Miss!");
                guesses[row][col] = 'O';
                rounds++;
            }
            else if (board[row][col] == 2){
                System.out.println("Hit!");
                guesses[row][col] = 'X';
                rounds++;
                patrolBoatLife--;
                if (patrolBoatLife == 0)
                    System.out.println("You sunk the patrol boat!");
            }
            else if (board[row][col] == 3){
                System.out.println("Hit!");
                guesses[row][col] = 'X';
                rounds++;
                destroyerLife--;
                if (destroyerLife == 0)
                    System.out.println("You sunk the destroyer!");
            }
            else if (board[row][col] == 4){
                System.out.println("Hit!");
                guesses[row][col] = 'X';
                rounds++;
                battleShipLife--;
                if (battleShipLife == 0)
                    System.out.println("You sunk the battleship!");
            }
            else{
                System.out.println("???");
            }
            displayGuesses(guesses);
        }
        System.out.println("You Win, you used " + rounds + " attacks"); 
    }
    public static void displayGuesses(char[][] g) {
        System.out.print(" ");
        for (int c=1; c<=g[0].length; c++)
            System.out.print(c);
        System.out.println();
        for (int row=0; row<g.length; row++) {
            System.out.print(""+(char)('A'+row));
            for (int col=0; col<g[row].length; col++) {
                if (g[row][col]=='O')
                    System.out.print("O");
                else if (g[row][col]=='X')
                    System.out.print("X");
                else
                    System.out.print(".");
            }
            System.out.println(); 
        }               
    }
}