package Week1;

import java.util.Scanner;

public class NewClass4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.println("1. triangle");
        System.out.println("2. square");
        System.out.println("3. circle");
        System.out.print("select: ");
        char a = input.next().charAt(0); 

        double aa = 0, bb = 0;

        switch (a) {
            case '1':
                System.out.print("base: ");
                aa = input.nextDouble();
                System.out.print("hight: ");
                bb = input.nextDouble();
                System.out.println("area = " + (0.5 * aa * bb));
                break;
            case '2':
                System.out.print("base: ");
                aa = input.nextDouble();
                System.out.print("long: ");
                bb = input.nextDouble();
                System.out.println("area = " + (aa * bb));
                break;
            case '3':
                System.out.print("radius: ");
                aa = input.nextDouble();
                double area = Math.PI * Math.pow(aa, 2);
                System.out.printf("area = %.2f\n", area);
                break;

        }
    }
}