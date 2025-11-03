import java.util.Scanner;

public class NumberArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements (n > 1): ");
        int n = input.nextInt();

        if (n <= 1) {
            System.out.println("n ต้องมากกว่า 1");
            return;
        }

        int[] numbers = new int[n];
        int sum = 0;
        int max, min;

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = input.nextInt();
        }

        max = min = numbers[0];

        for (int num : numbers) {
            sum += num;
            if (num > max) max = num;
            if (num < min) min = num;
        }

        System.out.println("ผลรวมของอะเรย์คือ " + sum);
        System.out.println("ค่าที่มากที่สุดในอะเรย์คือ " + max);
        System.out.println("ค่าที่น้อยที่สุดในอะเรย์คือ " + min);

    }
}