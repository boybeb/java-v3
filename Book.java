public class Book {
    String namebook;
    int pricebook;
    
    public void setnamebook(String namebook){
        this.namebook=namebook;
    }
         
   public String getnamebook(){
       return namebook;
   }
             
   public void setpricebook(int pricebook){
       this.pricebook=pricebook;
   }
            
   public int getpricebook(){
       return pricebook;
}
    public static void main(String[] args) {
        Book ss = new Book();
        ss.setnamebook("SD");
        ss.setpricebook(100);
        System.out.println(ss.getnamebook()+ss.getpricebook());
    }
}
