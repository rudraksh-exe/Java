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

    void setBalance(int balance)
    {
        this.balance = balance;
    }

    int getBalance()
    {
        return balance;
    }

    void deposit(int amount)
    {
        this.balance = this.balance + amount;
    }

    void withdraw(int amount)
    {
        if (amount <= this.balance)
            this.balance = this.balance - amount;
        else
            System.out.println("Insufficient balance");
    }
}

class P1_1_5
{
    public static void main(String[] args)
    {
        BankAccount account = new BankAccount();
        account.setBalance(1000);
        account.deposit(500);
        account.withdraw(300);
        System.out.println("Balance: " + account.getBalance());
        account.withdraw(5000);
    }
}
