package main.java1.PredicateGL;

import java.util.function.Predicate;

public class PredicateClassStringLength {
    public static void main(String[] args) {
        Predicate<String> p = s->s.length()>15;
        System.out.println("1" + p.test("Hello"));
        System.out.println("2" + p.test("Hello World"));
        System.out.println("3" + p.and(s->s.length()<10).test("Hello World"));
        System.out.println("4" + p.or(s->s.length()<10).test("Hello World"));
        System.out.println("5" + p.negate().test("Hello World"));
        System.out.println("6" + Predicate.isEqual("Hello").test("Hello"));
        Predicate<String> p1 = s->s.equals("Hello");
        System.out.println("7" + p1.test("Hello"));
    }
}
