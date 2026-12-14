/*
 * P5  |  Thu 10 Dec 2026  |  pause at Telusko 5:14:42, after: Encapsulation, getters and setters · this keyword
 *
 * WAP to deposit and withdraw money for class BankAccount using private data members,
 * getters/setters and the this keyword.
 *
 * Main class: P5
 */

package java_lang.week1.d10_12;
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

public class P5
{
    public static void main (String[] args)
    {
        BankAccount obj = new BankAccount();
        obj.getBalance();
        obj.setBalance(5000);
        obj.getBalance();
        
    }
}