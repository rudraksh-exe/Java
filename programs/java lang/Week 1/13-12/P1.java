/*
 * P1  |  Sun 13 Dec 2026  |  pause at Telusko 8:45:45, after: Enums
 *
 * WAP to print a coffee menu and calculate the bill for 2 medium and 1 large coffee for enum
 * CoffeeSize using an enum constructor, values(), ordinal() and switch.
 *
 * Main class: P1
 */

package java_lang.week1.d13_12;
enum CoffeeSize
{
    Medium(350),Large;
    private int price;
    private CoffeeSize()
    {
        price=500;
    }
    private CoffeeSize(int price)
    {
        this.price=price;
    }
    public int getPrice() 
    {
        return price;
    }
    
}

public class P1
{
    public static void main(String[] args) 
    {
        System.out.println("Coffee Menu");
        for (CoffeeSize obj : CoffeeSize.values())
        {
            System.out.println(obj.ordinal()+" CoffeeSize : " + obj + " : Price : " + obj.getPrice());
        }
        CoffeeSize cSize = CoffeeSize.Medium;
        CoffeeSize cSize2 = CoffeeSize.Medium;
        CoffeeSize cSize3 = CoffeeSize.Large;

        int total = cSize.getPrice()+cSize2.getPrice()+cSize3.getPrice();
        System.out.println("Total bill is : " + total);
    }
}