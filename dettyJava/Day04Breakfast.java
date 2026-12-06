public class Day04Breakfast {

    // 1. Print characters at even indexes
    public static void printEvenIndexCharacters(String word) {

        for (int i = 0; i < word.length(); i += 2) {
            System.out.print(word.charAt(i) + " ");
        }

        System.out.println();
    }

    // 2. Sum numbers from 1 to 100 divisible by 5
    public static int sumDivisibleByFive() {

        int sum = 0;

        for (int i = 1; i <= 100; i++) {

            if (i % 5 == 0) {
                sum += i;
            }
        }

        return sum;
    }

    // 3. Find the index of a given value
    public static int findIndex(int[] numbers, int target) {

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        // Question 1
        String word = "SEMICOLON";

        System.out.println("Characters at even indexes:");
        printEvenIndexCharacters(word);

        // Question 2
        System.out.println("Sum divisible by 5:");
        System.out.println(sumDivisibleByFive());

        // Question 3
        int[] numbers = {2, 4, 6, 8, 10};

        System.out.println("Index of 8:");
        System.out.println(findIndex(numbers, 8));

        System.out.println("Index of 15:");
        System.out.println(findIndex(numbers, 15));
    }
}