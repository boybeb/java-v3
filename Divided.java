import java.util.Scanner;

public class Divided {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("n: ");
        int n = input.nextInt();

        System.out.print("m: ");
        int m = input.nextInt();

        System.out.print("From 1 to " + n + ", the numbers that are divisible by " + m + " are: ");

        
        for (int i = 1; i <= n; i++) {
            if (i % m == 0) {
                 System.out.print(i+" ");
            }
           
        }

        System.out.println(" ");
    }
}