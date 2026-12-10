public class LoopWarmup {
    public static void main(String[] args) {
        // Part A: while countdown
        int n = 5;
        while (n > 0) {
            System.out.println(n);
            n--;
        }
        System.out.println("Liftoff!");

        // Part B: for loop
        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Part C: running total
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Sum of 1 to 100 is " + sum);
    }
}
