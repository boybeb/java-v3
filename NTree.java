import java.util.Scanner;
public class NTree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Number : ");
        int a = input.nextInt();
        
        for (int b = 1; b <=a; b++) {
                        for (int c = 1; c<= b; c++) {
                System.out.print(c + " ");
            }
            System.out.println(" ");
        }
    }
}
