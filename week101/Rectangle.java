package week101;
public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {

double[] SD = {width, height};

        for (double SS : SD) {
            if (SS <= 0) {
                System.out.println("Invalid dimensions");
                return 0;
            }
        }
        double area = width * height;
        System.out.println("area : " + area);
         return area;
    }
}
