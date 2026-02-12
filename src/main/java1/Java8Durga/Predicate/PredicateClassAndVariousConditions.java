package main.java1.Java8Durga.Predicate;
import java.util.*;
import java.util.function.Predicate;
public class PredicateClassAndVariousConditions {
    public static void main(String[] args) {
        Predicate<String> p = i -> i.length()>10;
        System.out.print(p.test("Balaji Seshadri"));
        Predicate<Collection> c = i -> i.isEmpty();
        ArrayList list = new ArrayList();
        list.add("Padma");
        list.add("Pappu");
        list.add("Amma");
        list.add("Aunty");
        list.add("Aunty");
        System.out.println(c.test(list));
        int x1[] = {0, 5, 10, 15, 20, 25, 30, 35};
        Predicate<Integer> p1 = i -> i>10 && i<20;
        Predicate<Integer> p2 = i -> i%5==0;

        System.out.println("The numbers greater than 10 are");
        m1(p1,x1);
        System.out.println("The numbers NOT greater than 10 are");
        m1(p1.negate(),x1);
        System.out.println("The numbers greater than 10 and less than 20 are");
        m1(p1.and(p2),x1);
        System.out.println("The numbers greater than 10 or less than 20 are");
        m1(p1.or(p2),x1);

    }
    public static void m1(Predicate<Integer> p, int[] x2){
        for(int x3:x2) {
            System.out.print(x3 + " "+p.test(x3)+" ");
        }
        System.out.println();
    }
}