// Syntax cheat sheet 2.2 (Tue 15 Dec 2026): User input: BufferedReader, Scanner, try-with-resources, Threads and multiple threads, Thread priority, sleep, Runnable and lambda, Booleans and numbers: int, float, round, math, User input and control flow: if, else if, else.
// Only syntax shown in the video segments of the day: Telusko 9:55:29–10:47:45; Dave Gray 1:10:48–1:42:15.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet2_2
{
    public static void main(String[] args) throws Exception
    {
        if (args.length > 0)
            userInput();
    }

    // 1. User input: System.in.read, BufferedReader, Scanner, try-with-resources (9:55:29)
    static void userInput() throws IOException
    {
        System.out.print("Enter a number: ");
        try (BufferedReader bf = new BufferedReader(new InputStreamReader(System.in)))   // closed by itself
        {
            int num = Integer.parseInt(bf.readLine());
            System.out.println(num * 2);
        }
        finally
        {
            System.out.println("finally always runs");
        }
        // Scanner sc = new Scanner(System.in);  int n = sc.nextInt();   reads an int directly
    }
}
