import java.util.ArrayList;
import java.util.Scanner;

public class StringLength {

    public static ArrayList<Integer> stringLengths(String[] words) {
        ArrayList<Integer> result = new ArrayList<>();

        for (String word : words) {
            if (word.length() > 0) {
                result.add(word.length());
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] words = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter a word (press Enter for empty): ");
            words[i] = input.nextLine();
        }

        ArrayList<Integer> answer = stringLengths(words);

        System.out.println(answer);

        input.close();
    }
}