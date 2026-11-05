import java.util.Scanner;

public class u {
   public u() {
   }

   public static void main(String[] var0) {
      Scanner in = new Scanner(System.in);
      System.out.print("age? ");
      int age = in.nextInt();
      
      System.out.print("name? ");
      String name = in.nextLine();

      System.out.printf("%s is %d years old.\n", name, age);
      in.close();
   }

   
}
