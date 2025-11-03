import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random(); // สร้างอ็อบเจ็กต์สำหรับสุ่มตัวเลข

        int max = 100; // ขอบเขตของตัวเลข (0 - max)
        int randomNumber = random.nextInt(max + 1); // สุ่มตัวเลขตั้งแต่ 0 ถึง max

        System.out.print("โปรดทำการทายตัวเลขระหว่าง 0 และ " + max + " : ");
        int number = input.nextInt(); // รับค่าจากผู้ใช้

        int count = 1; // ตัวนับจำนวนรอบที่เล่น

        // วนลูปจนกว่าผู้เล่นจะทายถูก
        while (number != randomNumber) { 
            if (number > randomNumber) {
                System.out.println("คุณทายสูงเกินไป");
            } else {
                System.out.println("คุณทายต่ำเกินไป");
            }

            System.out.print("คุณทายไปแล้ว " + count + " ครั้ง แต่ยังไม่ถูกต้อง โปรดทำการทายตัวเลขระหว่าง 0 และ " + max + " อีกครั้ง: ");
            number = input.nextInt(); // รับค่าทายใหม่จากผู้ใช้
            count++; // เพิ่มจำนวนรอบ
        }

        // แสดงผลลัพธ์เมื่อทายถูก
        System.out.print("ถูกต้อง ");
        if (count == 1) {
            System.out.println("คุณทายถูกในครั้งเดียว คุณสุดยอดมาก !");
        } else if (count >= 2 && count <= 5) {
            System.out.printf("คุณทาย %d ครั้ง คุณยอดเยี่ยมมาก%n", count);
        } else if (count >= 6 && count <= 10) {
            System.out.printf("คุณทาย %d ครั้ง คุณเก่งมาก%n", count);
        } else {
            System.out.printf("คุณทาย %d ครั้ง คุณไม่เลวเลย%n", count);
        }

        input.close(); // ปิด Scanner
    }
}