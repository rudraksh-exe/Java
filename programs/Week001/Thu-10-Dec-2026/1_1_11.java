/*
 * 1.1.11  |  Thu 10 Dec 2026  |  pause at Telusko 7:05:33, after: Dynamic method dispatch
 *
 * WAP to add numbers and make animal sounds for classes Calculator and Animal using method
 * overloading (compile-time) and method overriding (runtime polymorphism).
 *
 * Main class: P1_1_11
 */
class Calc 
{
    int add(int a,int b)
    {
        return a+b; 
    }
    int add(int a,int b,int c)
    {
        return a+b+c;
    }
    double add(double a,double b)
    {
        return a+b;
    }
}
class Animal 
{
    int sound()
    {
        return 10 ;
    }
}
class AnimalUpdate extends Animal
{
    int sound()
    {
        return 20;
    }
}
class P1_1_11
{
    public static void main (String[] args)
    {
        Calc obj=new Calc();
        Animal obj1=new Animal();
        obj.add(2,3);
        obj.add(2,3,4);
        obj.add(2.5,2.9);
        obj1.sound();
        AnimalUpdate obj2 = new AnimalUpdate();
        obj2.sound();
    }

}