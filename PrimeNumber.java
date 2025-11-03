import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = input.nextInt();
        boolean l ;
        
        if (n <= 1) {
            System.out.println("Not prime");
        } else {
            l = true;

            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    l = false;
                    break;
                }
            }

            if (l) {
                System.out.println("This is prime number");
            } else {
                System.out.println("Not prime");
            }
        }
    }
}