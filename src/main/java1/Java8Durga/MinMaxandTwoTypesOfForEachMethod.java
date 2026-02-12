package main.java1.Java8Durga;
import java.util.*;




public class MinMaxandTwoTypesOfForEachMethod {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Balaji");
        list.add("Appa");
        list.add("Amma");
        list.add("Pappu");
        list.add("Aunty");
        list.add("Aunty");
        String name1 = list.stream().min((i1,i2)->i1.compareTo(i2)).get();
        System.out.println(name1);
        list.add("Balaji");
        list.add("Appa");
        list.add("Amma");
        list.add("Pappu");
        list.add("Aunty");
        list.add("Aunty");
        String name2 = list.stream().max((i1,i2)->i1.compareTo(i2)).get();
        System.out.println(name2);
        List<Integer> listInt = new ArrayList<>();
        listInt.add(100);
        listInt.add(30);
        listInt.add(212);
        listInt.add(303);
        listInt.add(50);
        listInt.add(1000);
        Integer listIntValue = listInt.stream().max((i1,i2)->i2.compareTo(i1)).get();
        System.out.println(listIntValue);
        /*
            Optional<String> name2 = Optional.ofNullable(null);
            System.out.println(name2);
            String result = name2.orElse(null);
            System.out.println(result);
        */
    }
}