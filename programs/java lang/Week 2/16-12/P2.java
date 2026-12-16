/*
 * P2  |  Tue 15 Dec 2026  |  pause at Telusko 10:47:45, after: Thread priority, sleep, Runnable and lambda
 *
 * WAP to print the table of 5 and the table of 7 at the same time for class TableOfFive
 * (extends Thread) and a Runnable lambda using start(), sleep() and setPriority().
 *
 * Main class: P2
 */

class TableOfFive extends Thread
{
    public void run()
    {
        for(int i=0;i<=10;i++)
        {
            int x= 5*i;
            System.out.println("5*"+i+"="+x);
            try 
            {
                Thread.sleep(5);
            }
            catch ( InterruptedException e)
            {
               e.printStackTrace();
            }
        }
    }
}
public class P2
{
    public static void main(String[] args) 
    {
        Runnable obj1 = () ->
            {
                
                
                for(int i=0;i<=10;i++)
                {
                    int x = 7*i;
                    System.out.println("7*"+i+"="+x);
                    try 
                    {
                        Thread.sleep(5);
                    }
                    catch ( InterruptedException e)
                    {
                    e.printStackTrace();
                   }
                }
                
            };
        TableOfFive objFive = new TableOfFive();
        Thread t1 = new Thread(obj1);
        
        t1.start();
        objFive.start();
        
    }
}    