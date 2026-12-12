/*
 * 1.1.8  |  Thu 10 Dec 2026  |  pause at Telusko 6:15:28, after: Inheritance: single, multilevel, multiple
 *
 * WAP to calculate a student's total and percentage through classes Learner, Marks and Result
 * using multilevel inheritance.
 *
 * Main class: P1_1_8
 */
class Learner
{
    String name;
    int rollNo;
}

class Marks extends Learner
{
    int maths, science, english;
}

class Result extends Marks
{
    int total;
    double percentage;

    void calculate()
    {
        total = maths + science + english;
        percentage = total / 3.0;
    }

    void show()
    {
        System.out.println(rollNo + " " + name + " total: " + total + " percentage: " + percentage);
    }
}

class P1_1_8
{
    public static void main(String[] args)
    {
        Result result = new Result();
        result.name = "Rudraksh";
        result.rollNo = 1;
        result.maths = 80;
        result.science = 75;
        result.english = 85;
        result.calculate();
        result.show();
    }
}
