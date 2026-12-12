// Syntax cheat sheet 2.5 (Fri 18 Dec 2026): var (local variable type inference), Sealed classes, Records.
// Only syntax shown in the video segments of the day: Telusko 12:49:28–13:32:51.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_5
{
    public static void main(String[] args) throws InterruptedException
    {
        varKeyword();
        sealedClasses();
        records();
    }

    // 1. var: type taken from the value (12:49:28)
    static void varKeyword()
    {
        var num = 8;                                       // int
        var nums = new int[5];                             // local variables only, and a value is required
        var text = "Java";
        System.out.println(num + " " + nums.length + " " + text);
    }

    // 2. Sealed classes: sealed, permits, final, non-sealed (12:59:19)
    static void sealedClasses()
    {
        Vehicle v = new SportsBike();                      // allowed because Bike is non-sealed
        v.show();
        // class Truck extends Vehicle  is an error: Truck is not in the permits list
    }

    // 3. Records (13:09:24)
    static void records()
    {
        Alien a1 = new Alien(1, "Navin");
        Alien a2 = new Alien(1, "Navin");
        System.out.println(a1);                            // toString() is made by itself
        System.out.println(a1.name() + " " + a1.equals(a2));   // getters are id() and name()
        try
        {
            Alien a3 = new Alien(0, "Zero");
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e);
        }
    }

    static sealed class Vehicle permits Car, Bike
    {
        void show()
        {
            System.out.println("in Vehicle");
        }
    }

    static final class Car extends Vehicle                 // final: no child class allowed
    {
    }

    static non-sealed class Bike extends Vehicle           // non-sealed: open again for any child class
    {
        void show()
        {
            System.out.println("in Bike");
        }
    }

    static class SportsBike extends Bike
    {
    }

    record Alien(int id, String name)
    {
        public Alien                                       // compact constructor: checks the values
        {
            if (id == 0)
                throw new IllegalArgumentException("id cannot be zero");
        }
    }
}
