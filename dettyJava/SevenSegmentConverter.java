import java.util.Scanner;

public class SevenSegmentConverter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.print("Enter an 8-bit binary value: ");
            String binary = input.nextLine();

            if (binary.length() != 8 || !binary.matches("[01]{8}")) {
                System.out.println("Invalid input. Enter exactly 8 bits using 0 and 1.");
                continue;
            }

            boolean A = binary.charAt(0) == '1';
            boolean B = binary.charAt(1) == '1';
            boolean C = binary.charAt(2) == '1';
            boolean D = binary.charAt(3) == '1';
            boolean E = binary.charAt(4) == '1';
            boolean F = binary.charAt(5) == '1';
            boolean G = binary.charAt(6) == '1';

            char[][] display = new char[5][4];

            for (int row = 0; row < 5; row++) {
                for (int column = 0; column < 4; column++) {
                    display[row][column] = ' ';
                }
            }

            // Segment A - Top
            if (A) {
                for (int column = 0; column < 4; column++) {
                    display[0][column] = '#';
                }
            }

            // Segment F - Upper Left
            if (F) {
                display[1][0] = '#';
            }

            // Segment B - Upper Right
            if (B) {
                display[1][3] = '#';
            }

            // Segment G - Middle
            if (G) {
                for (int column = 0; column < 4; column++) {
                    display[2][column] = '#';
                }
            }

            // Segment E - Lower Left
            if (E) {
                display[3][0] = '#';
            }

            // Segment C - Lower Right
            if (C) {
                display[3][3] = '#';
            }

            // Segment D - Bottom
            if (D) {
                for (int column = 0; column < 4; column++) {
                    display[4][column] = '#';
                }
            }

            System.out.println("\nSeven Segment Display:");

            for (int row = 0; row < 5; row++) {
                for (int column = 0; column < 4; column++) {
                    System.out.print(display[row][column]);
                }
                System.out.println();
            }

            System.out.print("Enter another value? (yes/no): ");
            String answer = input.nextLine();

            if (!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("y")) {
                break;
            }
        }

        input.close();
    }
}
