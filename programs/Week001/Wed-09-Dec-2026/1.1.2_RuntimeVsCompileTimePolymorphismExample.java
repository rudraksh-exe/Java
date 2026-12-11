/*
 * Wed 09 Dec 2026  |  Topic: Packages, access modifiers, polymorphism, dynamic method dispatch
 *
 * WAP to add numbers and make animal sounds for classes Calculator and Animal using method
 * overloading (compile-time) and method overriding (runtime polymorphism).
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
class main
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