/*
 * 1.1.4  |  Thu 10 Dec 2026  |  pause at Telusko 4:48:50, after: StringBuffer and StringBuilder
 *
 * WAP to create a college email id from a student's first name and surname for a String and a
 * StringBuffer using charAt(), concat(), append(), insert() and toString().
 *
 * Main class: P1_1_4
 */
class P1_1_4
{
    public static void main(String[] args)
    {
        String first = "rudraksh";
        String surname = "mehta";

        String id = first.charAt(0) + surname;             // first letter + surname
        String email1 = id.concat("@college.edu");
        System.out.println(email1);

        StringBuffer sb = new StringBuffer(surname);
        sb.insert(0, first.charAt(0));
        sb.append("@college.edu");
        String email2 = sb.toString();
        System.out.println(email2);
    }
}
