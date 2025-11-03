package week101;
public abstract class Shape {
    private double area;

    public abstract double calculateArea();
    

    public void setArea(double area) {
        this.area = area;
    }

    public void printShapeType() {
        System.out.println("This is a shape.");
    }
}