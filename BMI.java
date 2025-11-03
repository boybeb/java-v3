 import java.util.Scanner ;
    public class BMI{
    public static void main (String[] rages){
                Scanner input = new Scanner (System.in);
        System.out.print("ใส่่ค่า น้ำหนัก = ");
        double W = input.nextDouble();
        System.out.print("ใส่ค่า ส่วนสูง = ");
        double H = input.nextDouble();
               double S = H/100.0;
              double SS = S*S ;
              double BMI = W/SS;
        System.out.println(BMI);
                if(BMI > 30){
            System.out.println("โรคอ้วนอันตราย");
        }else if (BMI >=25){
            System.out.println("โรคอ้วน");
        }else if (BMI >=23){
            System.out.println("น้ำหนักเกิน");
        }else if (BMI >=18.5){
            System.out.println("สมส่วน");
        }else {
            System.out.println("น้ำหนักต่ำกว่าเกณฑ์");
        }
}
}
