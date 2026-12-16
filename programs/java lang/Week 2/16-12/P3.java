/*
 * P3  |  Wed 16 Dec 2026  |  pause at Telusko 11:05:55, after: Race condition, synchronized, thread states
 *
 * WAP to count website hits from two threads correctly for class Counter using a synchronized
 * method and join().
 *
 * Main class: P3
 */

class Counter
{
    int count;
    public synchronized void count()
    {
        count++;
    }
}
public class P3
{
    /**
     * @param args
     */
    public static void main(String[] args) throws InterruptedException
    {
        Counter c = new Counter();
        Runnable obj1 = () ->
        {
            for (int i = 0;i<50000 ; i++)
            {
                c.count();
            }
        };
        Runnable obj2 = () ->
        {
            for (int i = 0;i<50000 ; i++)
            {
                c.count();
            }
        };
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
        
        t1.join();
        t2.join();
        System.out.println(c.count);
    }

}