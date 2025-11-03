package Student;
public class Book {
   String bookname;
   int pricebook;
   
   public void setBookname (String bookname){
       this.bookname = bookname;
   }
   
   public String getBookname (){
       
       return bookname;
       
   }
      public void setpricebook (int pricebook){
       this.pricebook=pricebook;
   }
   
   public int getpricebook (){
       
       return pricebook;
       
}
    public static void main(String[] args) {
        Book sss = new Book();
        sss.setBookname("SD");
        sss.setpricebook(100);
        System.out.println(sss.bookname + sss.pricebook);
    }
    }
