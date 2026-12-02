import java.util.Scanner;

public class PizzaWahala {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of people: ");
        int people = input.nextInt();

        input.nextLine();

        System.out.print("Enter pizza type: ");
        String pizzaType = input.nextLine();
int slicesPerBox = 0;
int pricePerBox = 0;

if (pizzaType.equalsIgnoreCase("Sapa size")) {
    slicesPerBox = 4;
    pricePerBox = 2500;
}
else if (pizzaType.equalsIgnoreCase("Small Money")) {
    slicesPerBox = 6;
    pricePerBox = 2900;
}
else if (pizzaType.equalsIgnoreCase("Big boys")) {
    slicesPerBox = 8;
    pricePerBox = 4000;
}
else if (pizzaType.equalsIgnoreCase("Odogwu")) {
    slicesPerBox = 12;
    pricePerBox = 5200;
}
else {
else {
    System.out.println("Invalid pizza type.");
    input.close();
    return;
}
int boxes = (people + slicesPerBox - 1) / slicesPerBox;
int totalSlices = boxes * slicesPerBox;
int leftoverSlices = totalSlices - people;
int totalPrice = boxes * pricePerBox;
System.out.println("Boxes required: " + boxes);
System.out.println("Leftover slices: " + leftoverSlices);
System.out.println("Total price: ₦" + totalPrice);

input.close();

}
        
    }
}