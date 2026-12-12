/*
 * 1.1.2  |  Thu 10 Dec 2026  |  pause at Telusko 4:12:53, after: Arrays: create, 2D, jagged, 3D
 *
 * WAP to print the total marks of each student for a 2D array marks[3][3] using nested for
 * loops and the length property.
 *
 * Main class: P1_1_2
 */
class P1_1_2
{
    public static void main(String[] args)
    {
        int marks[][] = {{70, 80, 90}, {60, 65, 75}, {85, 95, 100}};

        for (int i = 0; i < marks.length; i++)
        {
            int total = 0;
            for (int j = 0; j < marks[i].length; j++)
                total = total + marks[i][j];
            System.out.println("Student " + (i + 1) + " total: " + total);
        }
    }
}
