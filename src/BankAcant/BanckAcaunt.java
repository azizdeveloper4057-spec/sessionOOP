package BankAcant;

public class BanckAcaunt {
   public String ownerName;
    public double balance;

    public  BanckAcaunt(String ownerName, double balance){
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposite( double amount){
        balance += amount;



    }
    public void withDrow(double amount){
        if (amount > balance){
            System.out.println("ne dostatochno sreststv");
            return;
        }
        balance -= amount;

    }
    public  void printBalance (){
        System.out.println("vash balance" + balance);
    }

}
