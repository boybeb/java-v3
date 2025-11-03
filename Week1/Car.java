package Week1;

import java.util.Scanner;

public class Car {
    String color = "";
    String wheel = "";
    String brand = "";
    int price = 0;
    String power = "";

    public void setSpeed() {
        Scanner input = new Scanner(System.in);
        System.out.print("Input speed: ");
        this.power = input.nextLine();
    
    }

    public String getSpeed() {
        return this.power;
    }

    public void setWeight() {
       
    }

    public double getWeight() {
        return 0; 
    }

 }