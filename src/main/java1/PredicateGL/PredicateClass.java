package main.java1.PredicateGL;
import java.util.function.Predicate;
import static main.java1.Java8Durga.Predicate.PredicateClassAndVariousConditions.m1;

public class PredicateClass {
    public static void main(String[] args) {
        //Predicate<Integer> p = I -> I>10;
        Predicate<Integer> p = I -> I%2==0;
        System.out.println(p.test(10));
        System.out.println(p.and(I->I<110).test(15));
        System.out.println(p.or(I->I<10).test(15));
        System.out.println(p.negate().test(15));
        System.out.println(Predicate.isEqual(10).test(10));
        Predicate<Integer> p1 = p2->p2.equals(100);
        System.out.println("p1.equals 100 " + p1.test(100));

        int x[] = {0,3,6,9,12,15,18};
        Predicate<Integer> p2 = p3->p3%2==0;
        m1(p2,x);
    }
}