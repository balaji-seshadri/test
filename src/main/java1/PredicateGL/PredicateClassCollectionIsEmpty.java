package main.java1.PredicateGL;

import java.util.ArrayList;
import java.util.function.Predicate;

public class PredicateClassCollectionIsEmpty {

    public static void main(String[] args) {
        ArrayList a1 = new ArrayList();
        a1.add("Balaji Seshadri");
        a1.add("Kovil Aunty");
        Predicate p1 = t -> !a1.isEmpty();
        System.out.println("P1 is not Empty " + p1.test(a1));

        ArrayList a2 = new ArrayList();
        Predicate p2 = t -> !a2.isEmpty();
        System.out.println("P2 is Empty " + p2.test(a2));
    }
}
