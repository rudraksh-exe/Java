/*
 * 1.2.1  |  Fri 11 Dec 2026  |  pause at Telusko 7:37:31, after: Wrapper classes
 *
 * WAP to find the total and average of marks stored as text for a String array using
 * Integer.parseInt(), autoboxing and intValue().
 *
 * Main class: P1_2_1
 */

public class P1_2_1
{
    public static void main(String[] args) 
    {
        String marksText[] = {"78", "85", "92"};
        int total=0;
        for (String m:marksText)
        {
            int mark = Integer.parseInt(m);
            total= total+mark;
        }
        int average= total/3;
        System.out.println("Total :"+ total);
        System.out.println("Average :"+ average);
    }
}