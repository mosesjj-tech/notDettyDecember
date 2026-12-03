public class RemoveDuplicates {

    public static int[] removeDuplicatesIn(int[] numbers) {

        int[] result = new int[numbers.length];
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {

            boolean found = false;

            for (int j = 0; j < count; j++) {

                if (numbers[i] == result[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result[count] = numbers[i];
                count++;
            }
        }

        int[] uniqueNumbers = new int[count];

        for (int i = 0; i < count; i++) {
            uniqueNumbers[i] = result[i];
        }

        return uniqueNumbers;
    }

    public static void main(String[] args) {

        int[] numbers = {1, 2, 2, 3, 1};

        int[] result = removeDuplicatesIn(numbers);

        System.out.print("Unique elements: ");

        for (int number : result) {
            System.out.print(number + " ");
        }
    }
}