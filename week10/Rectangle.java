package week10;
public class Rectangle implements Shape {
   private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        if (width <= 0 || height <= 0) {
            System.out.println("Invalid dimensions");
            return 0;
        } else {
            double area = width * height;
            System.out.println("Area: " + area);
            return area;
        }
    }
    @Override
    public void setArea() {
    }
        
    }

 

