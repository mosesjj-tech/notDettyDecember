public class ASCIIArtRenderer {

    public static void main(String[] args) {

        char[][] picture = new char[10][11];

        // Fill the array with spaces
        for (int row = 0; row < 10; row++) {
            for (int column = 0; column < 11; column++) {
                picture[row][column] = ' ';
            }
        }

        // Draw a tree
        picture[0][5] = '*';

        picture[1][4] = '*';
        picture[1][5] = '*';
        picture[1][6] = '*';

        picture[2][3] = '*';
        picture[2][4] = '*';
        picture[2][5] = '*';
        picture[2][6] = '*';
        picture[2][7] = '*';

        picture[3][2] = '*';
        picture[3][3] = '*';
        picture[3][4] = '*';
        picture[3][5] = '*';
        picture[3][6] = '*';
        picture[3][7] = '*';
        picture[3][8] = '*';

        picture[4][1] = '*';
        picture[4][2] = '*';
        picture[4][3] = '*';
        picture[4][4] = '*';
        picture[4][5] = '*';
        picture[4][6] = '*';
        picture[4][7] = '*';
        picture[4][8] = '*';
        picture[4][9] = '*';

        picture[5][2] = '*';
        picture[5][3] = '*';
        picture[5][4] = '*';
        picture[5][5] = '*';
        picture[5][6] = '*';
        picture[5][7] = '*';
        picture[5][8] = '*';

        picture[6][3] = '*';
        picture[6][4] = '*';
        picture[6][5] = '*';
        picture[6][6] = '*';
        picture[6][7] = '*';

        picture[7][4] = '*';
        picture[7][5] = '*';
        picture[7][6] = '*';

        picture[8][5] = '*';

        // Print the picture using nested loops
        for (int row = 0; row < 10; row++) {
            for (int column = 0; column < 11; column++) {
                System.out.print(picture[row][column]);
            }
            System.out.println();
        }
    }
}
