/*
 * P2  |  Mon 14 Dec 2026  |  pause at Telusko 9:55:29, after: throws (ducking exceptions)
 *
 * WAP to withdraw money from a wallet for class Wallet using a custom checked exception
 * InsufficientBalanceException, throw and throws.
 *
 * Main class: P2
 */

class InsufficientBalanceException extends Exception
{
    InsufficientBalanceException (String message)
    {
        super(message);
    }
}
class Wallet
{
    int balance = 0;
    void withdraw(int amount) throws InsufficientBalanceException
    {
        balance = balance-amount;
        if (amount>balance)
            throw new InsufficientBalanceException("Balance is only : "+ balance);
    }
}
public class P2
{
    public static void main(String[] args) 
    {
        Wallet obj = new Wallet();
        try
        {
            obj.withdraw(5000);
        }
        catch(InsufficientBalanceException e)
        {
            System.out.println(e);
        }
    }
}
