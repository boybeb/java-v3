import java.util.Scanner;
public class NTree2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Number : ");
        int a = input.nextInt();
        int s = 1;
        for (int b = 1; b <=a; b++) {
                        for (int c = 1; c<= b; c++) {
                System.out.print(s+ " ");
                s++;
            }
            System.out.println();
        }
    }
}
