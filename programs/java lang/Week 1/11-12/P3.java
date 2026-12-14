/*
 * P3  |  Fri 11 Dec 2026  |  pause at Telusko 8:07:22, after: Anonymous inner classes
 *
 * WAP to calculate the bill after discount for a regular and a premium customer for abstract
 * class Customer using anonymous inner classes.
 *
 * Main class: P3
 */

package java_lang.week1.d11_12;
abstract class Customer
{
    abstract double discount(double amount);
}
public class P3
{
    public static void main(String[] args) 
    {
        Customer regular = new Customer ()
        {
            double discount (double amount)
            {
                return amount - (amount * 0.05);
            }
        };
        Customer premium = new Customer()
        {
            double discount(double amount) 
            {
                return amount - (amount * 0.15);
            }
        };

        System.out.println(regular.discount(5000));
        System.out.println(premium.discount(5000));
    }
}
