import java.util.Scanner;

public class LoveFlower {

    public static boolean areInLove(int flower1, int flower2) {
        return (flower1 % 2 == 0 && flower2 % 2 != 0)
                || (flower1 % 2 != 0 && flower2 % 2 == 0);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Timmy's flower petals: ");
        int timmy = input.nextInt();

        System.out.print("Enter Sarah's flower petals: ");
        int sarah = input.nextInt();

        System.out.println(areInLove(timmy, sarah));

        input.close();
    }
}