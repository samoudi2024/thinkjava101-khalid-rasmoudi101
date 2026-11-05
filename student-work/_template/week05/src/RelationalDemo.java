public class RelationalDemo {
    public static void main(String[] args) {
        int x = 7;
        int y = 10;

        System.out.println("x == y is " + (x == y));
        System.out.println("x != y is " + (x != y));
        System.out.println("x > y is " + (x > y));
        System.out.println("x < y is " + (x < y));
        System.out.println("x >= 7 is " + (x >= 7));
        System.out.println("x <= 6 is " + (x <= 6));

        // int and double are compatible: the 5 becomes 5.0
        System.out.println("5 < 6.0 is " + (5 < 6.0));

        // The result of a relational operator is a boolean
        boolean bigger = y > x;
        System.out.println("bigger = " + bigger);
    }
}
