import java.util.Scanner;
public class Even {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input   : ");
        int a = input.nextInt();
        int b = 2;
        
        System.out.println("Number Even 1 - "+a);
        
        do {
            System.out.print(b+ " ");
            b+= 2; 
        } while (b <= a);
        }
   }
      