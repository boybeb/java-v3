import java.util.Scanner;

public class WhileInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;

        while (true) {
            System.out.print("Enter a number: ");
            int num = input.nextInt();
            
            if (num == -1) {
                break;
            }

            total += num;
        }

        System.out.println("\nSum of positive numbers: " + total);
    }
}