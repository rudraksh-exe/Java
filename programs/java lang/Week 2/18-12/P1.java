/*
 * P1  |  Fri 18 Dec 2026  |  pause at Telusko 12:25:17, after: Stream API: filter, map, reduce, sorted
 *
 * WAP to find the sum of squares of the even numbers in a list using forEach(), stream(),
 * filter(), map() and reduce().
 *
 * Main class: P1
 */

import java.util.Arrays;
import java.util.List;

public class P1 
{
    public static void main(String[] args) 
    {
        List<Integer> nums = Arrays.asList(18,9,4,6,88,3,4);
        
        int result = nums.stream()
            .filter(n -> n%2==0)
            .map(n-> n*n)
            .reduce(0, (c,e) -> c+e);

        System.out.println(result);
        
    }    
}