public class ReceiptTotal {

    public static void main(String[] args) {
        int quantity = 3;
        int unitPriceCents = 1899;   // $18.99 stored in cents

        // Total in cents: int * int stays an int, and nothing is lost here
        int totalCents = quantity * unitPriceCents;
        System.out.print("Total cost (cents): ");
        System.out.println(totalCents);

        // Both operands are ints, so Java uses integer division: it throws away
        // the remainder instead of keeping a fraction. 5697 / 100 is really 56.97,
        // but the .97 is cut off, so the answer shows $56 and the 97 cents vanish.
        int totalDollars = totalCents / 100;
        System.out.print("Total cost (whole dollars only): ");
        System.out.println(totalDollars);
    }
}
