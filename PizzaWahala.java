import java.util.Scanner;

public class PizzaWahala {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int slicesPerBox = 0;
        int pricePerBox = 0;

        System.out.print("Enter number of guests: ");
        int guests = input.nextInt();

        System.out.println("\nAvailable Pizza Types:");
        System.out.println("1. Sopo size");
        System.out.println("2. Small Money");
        System.out.println("3. Big boys");
        System.out.println("4. Odogwu");

        System.out.print("Choose pizza type (1-4): ");
        int choice = input.nextInt();

        String pizzaType = "";

        switch (choice) {

            case 1:
                pizzaType = "Sopo size";
                slicesPerBox = 4;
                pricePerBox = 2500;
                break;

            case 2:
                pizzaType = "Small Money";
                slicesPerBox = 6;
                pricePerBox = 2900;
                break;

            case 3:
                pizzaType = "Big boys";
                slicesPerBox = 8;
                pricePerBox = 4000;
                break;

            case 4:
                pizzaType = "Odogwu";
                slicesPerBox = 12;
                pricePerBox = 5200;
                break;

            default:
                System.out.println("Invalid pizza choice!");
                input.close();
                return;
        }

        if (guests <= 0) {
            System.out.println("Invalid number of guests!");
            input.close();
            return;
        }

        int boxes = (guests + slicesPerBox - 1) / slicesPerBox;

        int leftoverSlices = (boxes * slicesPerBox) - guests;

        int totalPrice = boxes * pricePerBox;

        System.out.println("\n===== PIZZA ORDER SUMMARY =====");

        System.out.println("Pizza Type: " + pizzaType);

        System.out.println("Number of boxes to buy: " + boxes);

        System.out.println("Leftover slices: " + leftoverSlices);

        System.out.println("Total Price: ₦" + totalPrice);

        input.close();
    }
}
