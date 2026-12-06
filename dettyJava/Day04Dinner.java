import java.util.Arrays;

public class Day04Dinner {

    public static int[] mergeSortedArrays(int[] first, int[] second) {

        int[] merged = new int[first.length + second.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < first.length && j < second.length) {

            if (first[i] < second[j]) {
                merged[k] = first[i];
                i++;
            } else {
                merged[k] = second[j];
                j++;
            }

            k++;
        }

        while (i < first.length) {
            merged[k] = first[i];
            i++;
            k++;
        }

        while (j < second.length) {
            merged[k] = second[j];
            j++;
            k++;
        }

        return merged;
    }

    public static void main(String[] args) {

        int[] first = {1, 3, 5, 7};
        int[] second = {2, 4, 6, 8};

        int[] result = mergeSortedArrays(first, second);

        System.out.println("First array: " + Arrays.toString(first));
        System.out.println("Second array: " + Arrays.toString(second));

        System.out.println("Merged sorted array: " + Arrays.toString(result));
    }
}