import java.util.Scanner;
public class NMT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Number : ");
        int a = input.nextInt();
        
         for (int i = 1; i <= a; i++) {
	for (int j= 1 ;j <=a; j++){
                        System.out.print(i + " x " + j + " = " + i*j + "       "  );
        }   
             System.out.println();
        }
  
    }}
