import java.util.Scanner;
public class CheckOddEven {
   public static void main(String[] args) {
       
    Scanner input = new Scanner(System.in);
    
    System.out.print("Enter an integer = ");
    int number = input.nextInt();
      
      if (number % 2 == 0 ) {
         System.out.println("่Is Even");
      } else {
         System.out.println("่Is odd");
      }
   }
}
