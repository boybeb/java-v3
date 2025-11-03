/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week1;

public class NewClass42 {
       public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
        for (int j = i; j < 10; j++) {
                System.out.print("   ");
            }

               for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*  ");
            }

            System.out.println();
        }
    }
}