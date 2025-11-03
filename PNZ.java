import java.util.Scanner;
public class PNZ {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input Number : ");
        int number = input.nextInt();
        
        if (number > 0)
            System.out.println("Positive");
        else if (number <0)
            System.out.println("Negative");
        else if (number == 0)
            System.out.println("Zero");
       
    }
}
