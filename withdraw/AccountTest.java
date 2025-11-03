package withdraw;

public class AccountTest {
    public static void main(String[] args) {
          Account me = new Account(300); 
          me.deposit(300);
          System.out.println(me.getBalance());

          me.withdraw(900);
          System.out.println(me.getBalance());
    }
}