public class ReceiptTotalFixed {

    public static void main(String[] args) {
        int quantity = 3;
        int unitPriceCents = 1899;   // $18.99 stored in cents

        int totalCents = quantity * unitPriceCents;

        // Dividing by 100.0 (a double) makes Java use floating-point division,
        // so the fraction is kept: 5697 / 100.0 is 56.97, not 56.
        double totalDollars = totalCents / 100.0;
        System.out.print("Total cost (dollars): ");
        System.out.println(totalDollars);

        // 1 / 3 has two int operands, so Java does integer division first and
        // gets 0. Only then is that 0 converted to 0.0 to fit in a double.
        // 1.0 / 3.0 has double operands, so Java does floating-point division
        // and keeps the fraction. The two lines look alike, but the division
        // happens in different ways.
        double y1 = 1 / 3;
        double y2 = 1.0 / 3.0;
        System.out.print("y1 (int division then converted): ");
        System.out.println(y1);
        System.out.print("y2 (floating-point division): ");
        System.out.println(y2);
    }
}
