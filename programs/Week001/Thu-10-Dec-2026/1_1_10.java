/*
 * 1.1.10  |  Thu 10 Dec 2026  |  pause at Telusko 6:34:11, after: Method overriding
 *
 * WAP to find the area of a rectangle and the volume of a box for classes Rectangle and Box
 * using method overriding.
 *
 * Main class: P1_1_10
 */
class Rectangle
{
    int length, breadth;

    Rectangle(int length, int breadth)
    {
        this.length = length;
        this.breadth = breadth;
    }

    int area()
    {
        return length * breadth;
    }
}

class Box extends Rectangle
{
    int height;

    Box(int length, int breadth, int height)
    {
        super(length, breadth);
        this.height = height;
    }

    int area()
    {
        return length * breadth * height;                  // volume of the box
    }
}

class P1_1_10
{
    public static void main(String[] args)
    {
        Rectangle rect = new Rectangle(5, 3);
        Box box = new Box(5, 3, 2);
        System.out.println("Area of rectangle: " + rect.area());
        System.out.println("Volume of box: " + box.area());
    }
}
