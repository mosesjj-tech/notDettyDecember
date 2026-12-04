public class DinnerDay03 {

    // 1. Count words longer than 5 letters
    public static int countLongWords(String sentence) {
        String[] words = sentence.split("\\s+");
        int count = 0;

        for (String word : words) {
            if (word.length() > 5) {
                count++;
            }
        }

        return count;
    }

    // 2. Print Fibonacci numbers up to 100
    public static void fibonacci() {
        int first = 0;
        int second = 1;

        while (first <= 100) {
            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println();
    }

    // 3. Reverse an array in place
    public static void reverseArray(int[] numbers) {
        int start = 0;
        int end = numbers.length - 1;

        while (start < end) {
            int temp = numbers[start];
            numbers[start] = numbers[end];
            numbers[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        String sentence = "Hello My People";

        System.out.println("Long words: " + countLongWords(sentence));

        System.out.print("Fibonacci numbers: ");
        fibonacci();

        int[] numbers = {1, 2, 3, 4, 5};

        reverseArray(numbers);

        System.out.print("Reversed array: ");

        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }
}