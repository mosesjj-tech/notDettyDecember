
import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[][] board = {
            {"1", "2", "3"},
            {"4", "5", "6"},
            {"7", "8", "9"}
        };

        String player = "X";

        for (int move = 1; move <= 9; move++) {

            System.out.println("\nCurrent Board:");

            for (int row = 0; row < 3; row++) {
                for (int column = 0; column < 3; column++) {
                    System.out.print(board[row][column] + " | ");
                }
                System.out.println();
                System.out.println("------------");
            }

            int position;

            while (true) {

                System.out.print("Player " + player + ", select a position (1-9): ");

                position = input.nextInt();

                if (position < 1 || position > 9) {
                    System.out.println("Invalid position. Choose 1 to 9.");
                    continue;
                }

                int row = (position - 1) / 3;
                int column = (position - 1) % 3;

                if (board[row][column].equals("X") ||
                    board[row][column].equals("O")) {

                    System.out.println("Position already occupied. Try again.");
                    continue;
                }

                board[row][column] = player;

                break;
            }

            if (checkWinner(board, player)) {
                displayBoard(board);
                System.out.println("Player " + player + " wins!");
                input.close();
                return;
            }

            if (player.equals("X")) {
                player = "O";
            } else {
                player = "X";
            }
        }

        displayBoard(board);
        System.out.println("Game ended in a draw!");

        input.close();
    }

    public static void displayBoard(String[][] board) {

        System.out.println("\nFinal Board:");

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                System.out.print(board[row][column] + " | ");
            }
            System.out.println();
            System.out.println("------------");
        }
    }

    public static boolean checkWinner(String[][] board, String player) {

        for (int row = 0; row < 3; row++) {
            if (board[row][0].equals(player) &&
                board[row][1].equals(player) &&
                board[row][2].equals(player)) {
                return true;
            }
        }

        for (int column = 0; column < 3; column++) {
            if (board[0][column].equals(player) &&
                board[1][column].equals(player) &&
                board[2][column].equals(player)) {
                return true;
            }
        }

        if (board[0][0].equals(player) &&
            board[1][1].equals(player) &&
            board[2][2].equals(player)) {
            return true;
        }

        if (board[0][2].equals(player) &&
            board[1][1].equals(player) &&
            board[2][0].equals(player)) {
            return true;
        }

        return false;
    }
}
