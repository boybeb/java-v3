package Week1;

public class TestDrive {
    public static void main(String[] args) {
        Car toyota = new  Car();
        toyota.color = "white";
        toyota.wheel = "standard";
        //toyota.power = "200";
        toyota.brand = "toyota";
        toyota.price = 1000000;
        System.out.println("color : "+toyota.color );
        System.out.println("wheel : "+toyota.wheel );
        toyota.setSpeed();
        System.out.println("power : "+toyota.getSpeed() );
        System.out.println("brand : "+toyota.brand );
        System.out.println("price : "+toyota.price );

            }
}
