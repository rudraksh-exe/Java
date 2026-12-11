/*
 * 1.2.4  |  Fri 11 Dec 2026  |  pause at Telusko 8:22:56, after: Interfaces
 *
 * WAP to print a document and scan a page for class AllInOneMachine using two interfaces
 * Printer and PageScanner.
 *
 * Main class: P1_2_4
 */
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

class P1_2_4
{
    public static void main(String[] args)
    {
        AllInOneMachine machine = new AllInOneMachine();
        machine.print("Report.pdf");
        machine.scan("Page 1");

        Printer p = machine;                         // same object used as a Printer
        p.print("Notes.pdf");

        PageScanner s = machine;                     // same object used as a PageScanner
        s.scan("Page 2");
    }
}
