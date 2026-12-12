/*
 * 1.1.9  |  Thu 10 Dec 2026  |  pause at Telusko 6:26:56, after: this() and super()
 *
 * WAP to open an account with a default balance and a savings account with interest for
 * classes Account and SavingsAccount using this() and super().
 *
 * Main class: P1_1_9
 */
class Account
{
    int balance;

    Account()
    {
        this(1000);                                        // default balance
    }

    Account(int balance)
    {
        this.balance = balance;
    }

    void show()
    {
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account
{
    int interest;

    SavingsAccount(int balance, int interest)
    {
        super(balance);
        this.interest = interest;
    }

    void showInterest()
    {
        System.out.println("Interest: " + interest + "%");
    }
}

class P1_1_9
{
    public static void main(String[] args)
    {
        Account account = new Account();
        account.show();
        SavingsAccount savings = new SavingsAccount(5000, 4);
        savings.show();
        savings.showInterest();
    }
}
