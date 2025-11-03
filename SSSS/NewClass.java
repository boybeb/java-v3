package SSSS;

public class NewClass extends NewClass2 {
    
 public void setdata(String name , int id){
        this.name = name;
        this.id = id;
        System.out.println("name :" + super.name);
        System.out.println("ID :" + super.id);
    }
}


