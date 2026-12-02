public class BreakFast {

    public static boolean areInLove(int flower1, int flower2) {

        if (flower1 % 2 == 0 && flower2 % 2 != 0) {
            return true;
        }

        if (flower1 % 2 != 0 && flower2 % 2 == 0) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        System.out.println(areInLove(4, 7));
        System.out.println(areInLove(3, 5));
        System.out.println(areInLove(2, 6));
    }
}