/*
 * 1.1.5  |  Thu 10 Dec 2026  |  pause at Telusko 5:11:11, after: this keyword
 *
 * WAP to deposit and withdraw money for class BankAccount using private data members,
 * getters/setters and the this keyword.
 *
 * Main class: P1_1_5
 */

class BankAccount
{
    private int balance;

    public int getBalance() 
    {
        return balance;
    }

    public void setBalance(int balance) 
    {
        this.balance = balance;
    }

    
}

public class P1_1_5
{
    public static void main (String[] args)
    {
        BankAccount obj = new BankAccount();
        obj.getBalance();
        obj.setBalance(5000);
        obj.getBalance();
        
    }
}