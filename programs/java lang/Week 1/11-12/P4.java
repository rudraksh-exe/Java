/*
 * P4  |  Fri 11 Dec 2026  |  pause at Telusko 8:27:11, after: Interfaces
 *
 * WAP to print a document and scan a page for class AllInOneMachine using two interfaces
 * Printer and PageScanner.
 *
 * Main class: P4
 */

package java_lang.week1.d11_12;
interface Printer
{
    void print(String document);                     // interface methods are public and abstract by default
}

interface PageScanner                                // renamed: Scanner is Java's input class
{
    void scan(String page);
}

class AllInOneMachine implements Printer, PageScanner
{
    public void print(String document)               // must be public: it implements an interface method
    {
        System.out.println("Printing " + document);
    }

    public void scan(String page)
    {
        System.out.println("Scanning " + page);
    }
}

public class P4
{
    public static void main(String[] args)
    {
        AllInOneMachine machine = new AllInOneMachine();
        machine.print("Report.pdf");
        machine.scan("Page 1");

        Printer p = machine;                      
        p.print("Notes.pdf");

        PageScanner s = machine;                   
        s.scan("Page 2");
    }
}
