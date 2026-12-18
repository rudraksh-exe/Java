/*
 * P2  |  Fri 18 Dec 2026  |  pause at Telusko 12:40:32, after: Parallel streams
 *
 * WAP to fill a list with 10 random marks, print the even marks in sorted order and find the
 * sum of all marks doubled using Random, sorted(), parallelStream(), mapToInt() and sum().
 *
 * Main class: P2
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class P2
{
    public static void main(String[] args) 
    {
        
        long size= 10000;
        List<Integer> nums = new ArrayList <>();
        Random ran = new Random(size);

        for (long i=0;i<size;i++)
            nums.add(ran.nextInt(1000));
        

        double startSeq = System.currentTimeMillis();
        long seq  = nums.stream()
            .filter(n -> n%2==0)
            .map(n -> {
                try 
                {Thread.sleep(1);}
                catch(Exception e){}
                return n*2;
            })
            .mapToInt(n -> n)
            .sum();
        double endSeq = System.currentTimeMillis();
        double timeSeq = endSeq-startSeq;
        double startSeqSort = System.currentTimeMillis();
        int seqSort = nums.stream()
            .filter(n -> n%2==0)
            .map(n -> {
                try 
                {Thread.sleep(1);}
                catch(Exception e){}
                return n*2;
                
            })
            .mapToInt(n -> n)
            .sorted()
            .sum();
        double endSeqSort = System.currentTimeMillis();
        double timeSeqSort= endSeqSort-startSeqSort;

        double startPara = System.currentTimeMillis();
        int para = nums.parallelStream()
            .filter(n -> n%2==0)
            .map(n -> {
                try 
                {Thread.sleep(1);}
                catch(Exception e){}
                return n*2;
                
            })
            .mapToInt(n -> n)
            .sum();

        double endPara = System.currentTimeMillis();
        double timePara = endPara-startPara;
        double startParaSort = System.currentTimeMillis();
        int paraSort = nums.parallelStream()
            .filter(n -> n%2==0)
            .map(n -> {
                try 
                {Thread.sleep(1);}
                catch(Exception e){}
                return n*2;
                
            })
            .mapToInt(n -> n)
            .sorted()
            .sum();
        double endParaSort = System.currentTimeMillis();
        double timeParaSort= endParaSort-startParaSort;
        System.out.println("Sequential: "+seq);
        System.out.println("Sequential time: "+timeSeq);
        System.out.println("Parallel: "+para);
        System.out.println("Parallel time: "+timePara);
        System.out.println("Sequential sort: "+seqSort);
        System.out.println("Sequential sort time: "+timeSeqSort);
        System.out.println("Parallel sort: "+paraSort);
        System.out.println("Parallel sort time"+timeParaSort);
        
    }
}
