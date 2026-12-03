public class Dinner {

    public static int secondLargest(int[] numbers) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int number : numbers) {
            if (number > largest) {
                second = largest;
                largest = number;
            } else if (number > second && number != largest) {
                second = number;
            }
        }

        if (second == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("No second largest number");
        }

        return second;
    }

    public static int countNegative(int[] numbers) {
        int count = 0;

        for (int number : numbers) {
            if (number < 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {-10, 5, 2, 8, -3, 8};

        System.out.println("Second largest: " + secondLargest(numbers));
        System.out.println("Negative numbers: " + countNegative(numbers));
    }
}