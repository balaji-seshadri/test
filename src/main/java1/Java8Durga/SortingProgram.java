package main.java1.Java8Durga;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.*;
public class SortingProgram {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(0);
        list.add(40);
        list.add(2000);
        list.add(202);
        list.add(201);
        List<Integer> listSortedAscending_or_DefaultNaturalSortingOrder = list.stream().sorted().collect(Collectors.toList());
        System.out.println(listSortedAscending_or_DefaultNaturalSortingOrder);
        List<Integer> listCustomizedSortingOrder = list.stream().sorted((i1,i2)->(i2.compareTo(i1))).collect(Collectors.toList());
        System.out.println(listCustomizedSortingOrder);
    }
}