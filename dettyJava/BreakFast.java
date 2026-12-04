import java.util.Scanner;

public class BreakFast {

    public static String[] splitWords(String sentence) {
        return sentence.split(" ");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        String[] words = splitWords(sentence);

        System.out.println(java.util.Arrays.toString(words));

        input.close();
    }
}