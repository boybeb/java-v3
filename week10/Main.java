package week10;

import java.util.Scanner;

public class Main {
      public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        System.out.print("Enter width: ");
        double width = scanner.nextDouble();

        System.out.print("Enter height: ");
        double height = scanner.nextDouble();

        Rectangle SD = new Rectangle(width, height);
        SD.calculateArea();
        
      
  }
}
 