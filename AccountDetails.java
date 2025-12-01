/*Create a class BankAccount with members AcctNo, balance, and AcctType.*/
public class AccountDetails {
    private Double balance;
    private String acc_type;
    private int accno;

    public AccountDetails(int accno, double balance, String acc_type) {
        this.acc_type = acc_type;
        this.balance = balance;
        this.accno = accno;

    }

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("deposit money: " + balance);
    }

    public void withdrawn(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(" withdrawn : " + amount);
        }else{
            System.out.println(" insufficient balance");
        }
    }
    public void displaydetails(){
        System.out.println("account number : "+ accno );
        System.out.println("account Type : "+ acc_type );
        System.out.println("account balance : "+ balance );
    }
    public static void main(String[] args){
        AccountDetails A1=new AccountDetails(101, 5000.0, "Savings");
        A1.displaydetails();

        AccountDetails A2=new AccountDetails(102,10000,"Savings");
        A2.deposit(10000);
        A2.withdrawn(5000) ;
        A2.displaydetails();
    }
}