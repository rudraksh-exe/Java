/*
 * P4  |  Thu 10 Dec 2026  |  pause at Telusko 4:51:30, after: Strings and the string pool · StringBuffer and StringBuilder
 *
 * WAP to create a college email id from a student's first name and surname for a String and a
 * StringBuffer using charAt(), concat(), append(), insert() and toString().
 *
 * Main class: P4
 */

package java_lang.week1.d10_12;
public class P4
{
    public static void main(String[] args)
    {
        String firstname = "rudraksh";
        String surname = "mehta";

        // String: first letter of firstname + "." + surname + domain
        String initial = "" + firstname.charAt(0);
        String emailstring = initial.concat(".").concat(surname).concat("@college.edu");

        // StringBuffer: start with surname, insert initial and dot at front, append domain
        StringBuffer emailbuffer = new StringBuffer(surname);
        emailbuffer.insert(0, firstname.charAt(0));
        emailbuffer.insert(1, ".");
        emailbuffer.append("@college.edu");

        System.out.println("String       : " + emailstring);
        System.out.println("StringBuffer : " + emailbuffer.toString());
    }
}