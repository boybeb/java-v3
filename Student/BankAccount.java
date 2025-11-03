package Student;

public class BankAccount {
    private double balance;
    
    public void deposit(double money)  {
        if(money>0){
        balance = money+balance;
            }
    else 
    {System.out.println("NoNoNo");

}}
    
  public void withdraw(double money)  {
    if(money <= balance){
    balance = money-balance;
    }else{
        System.out.println("No");
    }
  }
         
    public  double withdraw (){
        System.out.println(balance);
            return balance;
}
    public static void main(String[] args) {
       BankAccount ss = new BankAccount(); 
          ss.deposit(700);
          ss.withdraw(50);
          System.out.println(ss.withdraw());
    }
}
