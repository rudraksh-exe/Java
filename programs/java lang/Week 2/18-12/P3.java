/*
 * P3  |  Fri 18 Dec 2026  |  pause at Telusko 12:55:40, after: Optional, method and constructor references
 *
 * WAP to find the first name containing 'x', print all names in upper case and create Member
 * objects from the names using Optional, orElse(), method references and a constructor
 * reference.
 *
 * Main class: P3
 */

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class Member
{
    String name;

    Member(String name)
    {
        this.name = name;
    }

    void display()
    {
        System.out.println("Member: " + name);
    }
}

public class P3
{
    public static void main(String[] args)
    {
        List<String> names = Arrays.asList("Rudraksh", "Alex", "John", "Max", "Rahul");

        
        Optional<String> result = names.stream()
                                       .filter(n -> n.contains("x"))
                                       .findFirst();

        System.out.println("First name containing x: " + result.orElse("Not Found"));

        
        System.out.println("\nNames in Uppercase:");

        names.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println);

   
        List<Member> members = names.stream()
                                    .map(Member::new)
                                    .toList();

        System.out.println("\nMember Objects:");

        members.forEach(Member::display);
    }
}