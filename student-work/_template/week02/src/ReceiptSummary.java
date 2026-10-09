public class ReceiptSummary {

    public static void main(String[] args) {
        // Declare and assign the variables
        String itemName = "Backpack";
        int quantity = 3;
        int unitPriceCents = 1899;   // $18.99 stored in cents

        // Line 1: label and value built from separate print calls
        print("Item: ");
        System.out.println(itemName);

        // Line 2: built piece by piece
        System.out.print("Quantity: ");
        System.out.print(quantity);
        System.out.println(" units");

        // Line 3: unit price, still no total calculation
        System.out.print("Unit price: ");
        System.out.print(unitPriceCents);
        System.out.println(" cents");
    }
}
