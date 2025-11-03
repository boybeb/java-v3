package Week1;

public class Car2 {
    private String brand;
    private String model;
    private int year;
    
    public Car2 (String brand,String model,int year){
    this.brand = brand;
    this.model = model;
    this.year = year;
}
    public void setbrand (String brand){
    this.brand = brand;
    }
    public String getbrand (){
        return brand;
    }
    public void setmodel (String model){
    this.model = model;
    }
    public String getmodel (){
        return model;
}
    public void setyear (int year){
    this.year = year;
    }
    public int getyear (){
        return year;
}
    public static void main(String[] args) {
        Car2 ss = new Car2("SS","DD",1999);
//        ss.setbrand("SSDD");
//        ss.setmodel("SDSDSD");
//        ss.setyear(1234);
        System.out.println(ss.getbrand() + ss.getmodel() + ss.getyear());
    }
}