/*
 * Wed 09 Dec 2026  |  Topic: Abstract classes, inner classes, anonymous inner classes, interfaces
 *
 * WAP to print a document and scan a page for class AllInOneMachine using two interfaces
 * Printer and Scanner.
 */

interface Printer
{
    void print (String document);
}
interface Scanner
{
    void scan(String page);
}
class AllInOneMachine implements Printer , Scanner
{
    public static void main (String[] args)
    {
         AllInOneMachine machine = new AllInOneMachine();

        machine.print("Report.pdf");
        machine.scan("Page 1");

    }
}