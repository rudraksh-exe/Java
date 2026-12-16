// Syntax cheat sheet 2.1 (Mon 14 Dec 2026): Errors, exceptions and try-catch, Multiple catch and exception hierarchy, throw and custom exceptions, throws (ducking exceptions), Introduction, Installing Python 3 and PyCharm, Your First Python Program, How Python Code Gets Executed, Variables, Receiving Input, Type Conversion, Strings, Formatted Strings, String Methods, Arithmetic Operations, Operator Precedence.
// Only syntax shown in the video segments of the day: Telusko 9:10:41–9:55:29; Mosh 0:00:00–0:55:04.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet2_1
{
    public static void main(String[] args) throws Exception
    {
        exceptions();
    }

    // 1. Exceptions: try-catch, multiple catch, throw, custom, throws (9:10:41)
    static void exceptions()
    {
        int i = 0;
        int nums[] = new int[5];
        try
        {
            int j = 18 / i;
            System.out.println(nums[5]);
        }
        catch (ArithmeticException e)
        {
            System.out.println("Cannot divide by zero " + e);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Stay in your limit " + e);
        }
        catch (Exception e)
        {
            System.out.println("Something went wrong " + e);
        }
        try
        {
            checkAge(15);
        }
        catch (AgeException e)
        {
            System.out.println(e);
        }
    }

    static void checkAge(int age) throws AgeException     // throws: the caller must handle it
    {
        if (age < 18)
            throw new AgeException("Age must be 18 or more");
        System.out.println("Allowed");
    }

    static class AgeException extends Exception
    {
        public AgeException(String message)
        {
            super(message);                                // Exception's constructor stores the message
        }
    }
}
