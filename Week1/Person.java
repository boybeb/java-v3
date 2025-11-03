package Week1;
public class Person {
    private String name;
    private int age;
   
   public Person (String name,int age){
        this.name=name;
        this.age=age;
                 }
    
    public void setname(String name){
    this.name=name;
    }
    
    public String getname(){
   return name;
    }
    
    public void setage(int age){
 if(age>0){
             this.age=age;
}else{
     System.out.println("Invalid age");

}
    }
    public int getage(){
        return age;
    }
    
    public static void main(String[] args) {
        Person wasin = new Person("Boy",18);
     wasin.setage(20);
     wasin.setname("Wasin");
     
        System.out.println("Name : " + wasin.getname());
        System.out.println("Age : " +wasin.getage());
        
    }
    
}
