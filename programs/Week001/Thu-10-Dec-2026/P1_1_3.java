/*
 * 1.1.3  |  Thu 10 Dec 2026  |  pause at Telusko 4:29:39, after: Array of objects and enhanced for loop
 *
 * WAP to find the costliest book for an array of Book objects using an enhanced for loop.
 *
 * Main class: P1_1_3
 */
class Book
{
    int price;

    Book()
    {
        price = (int)(Math.random() * 100);
    }
}

public class P1_1_3
{
    public static void main(String[] args)
    {
        Book[] obj = new Book[5];
        int max = 0;

        for (int i = 0; i < obj.length; i++)
        {
            obj[i] = new Book();
        }

        for (Book b : obj)
        {
            System.out.println(b.price);

            if (b.price > max)
            {
                max = b.price;
            }
        }

        System.out.println("Costliest book price: " + max);
    }
}