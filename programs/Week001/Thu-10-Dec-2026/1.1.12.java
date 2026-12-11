/*
 * 1.1.12  |  Thu 10 Dec 2026  |  pause at Telusko 7:22:48, after: Object class: equals, toString, hashCode
 *
 * WAP to print and compare two laptops for class Laptop using overridden toString(), equals()
 * and hashCode().
 *
 * Main class: P1_1_12
 */
class Laptop
{
    String brand;
    int ram;
    Laptop(String brand,int ram)
    {
        this.brand=brand;
        this.ram=ram;
    }
    public String toString()
    {
        return "Laptop brand: "+ brand +" ram: "+ram ;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((brand == null) ? 0 : brand.hashCode());
        result = prime * result + ram;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Laptop other = (Laptop) obj;
        if (brand == null) {
            if (other.brand != null)
                return false;
        } else if (!brand.equals(other.brand))
            return false;
        if (ram != other.ram)
            return false;
        return true;
    }
   
}
class P1_1_12
{
    public static void main (String[] args)
    {
         Laptop l1 = new Laptop("Dell", 8);
        Laptop l2 = new Laptop("Dell", 8);
        Laptop l3 = new Laptop("HP", 16);

        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);

        System.out.println("l1 equals l2: " + l1.equals(l2));
        System.out.println("l1 equals l3: " + l1.equals(l3));

        System.out.println("l1 hashCode: " + l1.hashCode());
        System.out.println("l2 hashCode: " + l2.hashCode());
        System.out.println("l3 hashCode: " + l3.hashCode());
    }
}