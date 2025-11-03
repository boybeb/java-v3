package week101;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);

        System.out.print("Enter width : ");
        double a = input.nextDouble();
        
        System.out.print("Enter height : ");
        double b = input.nextDouble();
        
        
        Rectangle SS = new Rectangle(a, b);
        SS.calculateArea();

    }
}
