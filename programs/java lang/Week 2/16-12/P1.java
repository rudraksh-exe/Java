/*
 * P1  |  Tue 15 Dec 2026  |  pause at Telusko 10:15:25, after: User input: BufferedReader, Scanner, try-with-resources
 *
 * WAP to read the marks of 5 subjects from the keyboard and print the total and percentage
 * using BufferedReader, readLine(), Integer.parseInt() and try-with-resources.
 *
 * Main class: P1
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class P1
{
    public static void main(String[] args) 
    {
        int marks[] = new int[5];
        int i;
        try (BufferedReader br= new BufferedReader(new InputStreamReader(System.in)))
        {
            for (i=0;i<marks.length;i++)
            {
                System.out.println("Enter marks for " + i);
                marks[i]= Integer.parseInt(br.readLine());
            }
        }
        catch(IOException e)
        {
            System.out.println(e);
        }
        double avg;
        int total=0;
        for(i=0;i<marks.length;i++)
        {
            total=total+marks[i];      
        }
        avg=total/5;
        System.out.println(total);
        System.out.println(avg);
    }
}
