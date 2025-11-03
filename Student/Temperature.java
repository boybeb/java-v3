package Student;

public class Temperature {
    private double temp;
    
    public void setTemp(double temp) {
        this.temp = temp;

        if (temp == 100) {
            System.out.println("=100");
        } else if (temp > 100) {
            System.out.println("> 100 ");
        } else {
            System.out.println("< 100 ");
        }
    }

    public static void main(String[] args) {
        Temperature ss = new Temperature();
        ss.setTemp(150);
        System.out.println(ss.temp);
    }
//    public double getTemp() {
//        return temp;
    }
