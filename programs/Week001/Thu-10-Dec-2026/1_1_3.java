/*
 * 1.1.3  |  Thu 10 Dec 2026  |  pause at Telusko 4:29:39, after: Array of objects and enhanced for loop
 *
 * WAP to find the costliest book for an array of Book objects using an enhanced for loop.
 *
 * Main class: P1_1_3
 */
class Book
{
    String title;
    int price;
}

class P1_1_3
{
    public static void main(String[] args)
    {
        Book books[] = new Book[3];
        for (int i = 0; i < books.length; i++)
            books[i] = new Book();
        books[0].title = "Java";
        books[0].price = 450;
        books[1].title = "C++";
        books[1].price = 520;
        books[2].title = "Python";
        books[2].price = 380;

        Book costliest = books[0];
        for (Book b : books)
            if (b.price > costliest.price)
                costliest = b;
        System.out.println("Costliest book: " + costliest.title + " " + costliest.price);
    }
}
