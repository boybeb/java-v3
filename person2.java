public class person2 {
   private String name;
   private int age;
   
   public person2(String name,int age){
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
if (age>0){
     this.age=age;
 }else
{System.out.println("invide age");}

}
 public int getage(){
     return age;
 }
    public static void main(String[] args) {
        person2 atip = new person2("S",18);
            atip.setname("Atip");
            atip.setage(20);
            
        System.out.println(atip.getname()+atip.getage());        
        }
    }