/*
 * P1  |  Mon 14 Dec 2026  |  pause at Telusko 9:36:30, after: Multiple catch and exception hierarchy
 *
 * WAP to calculate the average marks and show a student's marks by position for an int array
 * using try with multiple catch blocks.
 *
 * Main class: P1
 */



public class P1
{
    public static void main(String[] args) 
    {
        int [] marks = new int[5];
        int total=0,i;
        double avg;
        for (i=0; i<5; i++)
        {
            marks[i] = (int) (Math.random()*100); 
        }
        try 
        {   
            //for (i=0; i<=5; i++)
            for (i=0; i<5; i++)
            {
                total= total + marks[i]; 
            }   
            //avg = total/0;
            avg = (double)total/5;
            System.out.println(avg);
            System.out.println(total);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array index is not reachable");
        }
        catch(ArithmeticException e)
        {
            System.out.println("Arithmetic excption");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }  
}    