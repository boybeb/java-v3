import java.util.Scanner;
public class G3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter P:  ");
        double P = input.nextDouble();
        
        System.out.print("Enter i:  ");
        double i = input.nextDouble();
        
        System.out.print("Enter n: ");
        double n = input.nextDouble();
        
        double I = (i/100)/12;
         
        double W = n*12;
        
        double T = P * I * Math.pow(1+I,W);
    
        double O = Math.pow(1+I,W)-1;
        double M = T/O;
                
        
      System.out.println("M is " +Math.round(M) + " When P = 200000");
    }
}
