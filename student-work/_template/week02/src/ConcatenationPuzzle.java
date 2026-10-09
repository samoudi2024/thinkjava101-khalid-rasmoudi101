public class ConcatenationPuzzle {

    public static void main(String[] args) {
        // Prediction: 5 + 6 + 7 is added first (left to right), so "18 is the total"
        System.out.println(5 + 6 + 7 + " is the total");

        // Prediction: the string comes first, so every + concatenates: "Total: 567"
        System.out.println("Total: " + 5 + 6 + 7);

        // Prediction: parentheses force the addition first, so "Total: 18"
        System.out.println("Total: " + (5 + 6 + 7));
    }
}
