/*
 * P2  |  Sun 13 Dec 2026  |  pause at Telusko 9:10:41, after: Lambda expressions · Types of interfaces
 *
 * WAP to add, subtract, multiply and find max of two numbers for interface Operation using
 * your own functional interface and lambda expressions.
 *
 * Main class: P2
 */

package java_lang.week1.d13_12;
@FunctionalInterface
interface Add
{
    int add(int a, int b);
}
@FunctionalInterface
interface Subtract
{
    int sub(int a, int b);
}
@FunctionalInterface
interface Multiply
{
    int mul(int a, int b);
}@FunctionalInterface
interface Divide
{
    double divide(double a, double b);
}
public class P2
{
    public static void main(String[] args) 
    {
     Add objAdd = (a,b) -> a+b ;   
     Subtract objSubtract = (a,b) -> a-b ;
     Multiply objMultiply = (a,b) -> a*b ;
     Divide objDivide = (a,b) -> a/b ;

     System.out.println(objAdd.add(10,12));
     System.out.println(objSubtract.sub(7, 3));
     System.out.println(objMultiply.mul(5,6 ));
     System.out.println(objDivide.divide(22 , 7));
    }
    
}