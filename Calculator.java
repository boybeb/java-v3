import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Number a : ");
        double a = input.nextDouble();
        
        System.out.print("Number b : ");
        double b = input.nextDouble();
        
        System.out.print("operator c : ");
        char c = input.next().charAt(0);
        
        switch (c){
             case '+' : System.out.print("Expected Output : " +(a+b)); break;
             case '-' : System.out.print("Expected Output : " +(a-b)); break;
             case '*' : System.out.print("Expected Output : " +(a*b)); break;
             case '/' : System.out.print("Expected Output : " +(a/b)); break;
             default : System.out.println("Error: Invalid operator");
             
    }
                }
            }

