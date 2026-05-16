import java.util.Scanner;
class InSufficientFundException extends Exception{
    InSufficientFundException(String str){
    super(str);
    }
}
class BankAccount{
    double accBalance = 200;
    double depomoney;
    double withdmoney;

    void depositMoney(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount of money you want to deposit: ");
        this.depomoney = sc.nextDouble();
        accBalance = accBalance + depomoney;
        System.out.println("Your money deposited succesfully");
        System.out.println("Your Current Account Balance = "+accBalance);
    }

    void currentbalance(){
        System.out.print("your current bank balance = "+accBalance);
    }

    void withdrawMoney(){
        Scanner sc = new Scanner(System.in);
       
        System.out.print("Enter amount of money you want to Withdraw: ");
        this.withdmoney = sc.nextDouble();
        try{
            if(withdmoney<accBalance){
                accBalance = accBalance - withdmoney;
                System.out.println("Money Withdrawed successfully");
                System.out.println("Your current bank balance: "+accBalance);
            }
            else{
                throw new InSufficientFundException("You can't withdraw money ");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
public class Lab10A2{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("============WelCome to CHAPARRI BANK OF DARSHAN============");
    BankAccount b1 = new BankAccount();
    System.out.println("If you want to check your bank balance then press 1\n \n If you want to deposit then press  2 \n \n  If you want to withdraw your money then press3\n");
    int a = sc.nextInt();

    if(a==1){
        b1.currentbalance();
    }
    else if(a==2){
        b1.depositMoney();
    }
    else if(a==3){
        b1.withdrawMoney();
    }
    }
}