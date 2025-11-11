import java.util.Scanner;

public class BankAccount {
    int accountNumber;
    Double balance;
    public BankAccount(int accountNumber,Double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;}
    public   void deposer(Double amount){
        //BankAccount bank=new BankAccount(1,13.00);
       balance+=amount;}
    public   void retirer(Double amount){
        balance-=amount;
        }
    public   void displayBalance(){
        System.out.println(" balance :"+balance );}


}
