package main.java1.streamsGL;

import java.lang.constant.ConstantDesc;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayListLength {

    public static void main(String[] args) {

        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Son - Balaji Seshadri");
        arrayList.add("Daughter - Padma Seshadri");
        arrayList.add("Father - Seshadri Srinivasan");
        arrayList.add("Mother - Brindha Seshadri");
        arrayList.add("Grandmother - Kovil Aunty");

        arrayList.stream().forEach(System.out::println);

        List<String> collectedList1 = arrayList.stream().collect(Collectors.toList());
        System.out.println(collectedList1);

        // Print the length of the array list
        String repeat1 = "++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n";
        repeat1 = repeat1.repeat(2);
        System.out.println(repeat1);

        arrayList.stream().filter(s->s.length() > 14)
                .forEach(System.out::println);


        List<String> collectedList2 = arrayList.stream().collect(Collectors.toList());
        System.out.println(collectedList2);

        String repeat2 = "++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n";
        repeat2 = repeat2.repeat(2);
        System.out.println(repeat2);


        List<String> collectedList3 = arrayList.stream().map(s -> s.toUpperCase()).filter(s->!s.contains("PADMA SESHADRI")).collect(Collectors.toList());
        System.out.println(collectedList3);

        String repeat3 = "{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}\n";
        repeat3 = repeat3.repeat(2);
        System.out.println(repeat3);

        List<String> collectedList4 = arrayList.stream().filter(s -> s.compareTo("Padma Seshadri") >= 2).collect(Collectors.toList());
        System.out.println(collectedList4);

        ArrayList<Integer> arrayListInt = new ArrayList<>();
        arrayListInt.add(111);
        arrayListInt.add(22);
        arrayListInt.add(323);
        arrayListInt.add(4334);
        arrayListInt.add(55);

        String repeat4 = "{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}\n";
        repeat4 = repeat4.repeat(2);
        System.out.println(repeat4);

        List<Integer> collectedList5 = arrayListInt.stream().sorted((i1,i2)->i1.compareTo(i2)).collect(Collectors.toList());
        System.out.println(collectedList5);

        String repeat5 = "{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}{}\n";
        repeat5 = repeat5.repeat(2);
        System.out.println(repeat5);

        long collectedList6 = arrayList.stream().filter(s->!s.toUpperCase().contains("PADMA SESHADRI")).count();
        System.out.println(collectedList6);

        Integer collectedList8 = arrayListInt.set(1,890).intValue();
        System.out.println(collectedList8);
        System.out.println(arrayListInt);

        Integer collectedList9 = arrayListInt.set(1,890).intValue();

        ConstantDesc collectedList10 = collectedList9.resolveConstantDesc(MethodHandles.lookup());
        System.out.println(collectedList10);

        String repeat8 = "{-}{-}{-}{-}{-}{-}{-}{-}{-}{-}{-}{-}{-}{-}\n";
        repeat8 = repeat8.repeat(2);
        System.out.println(repeat8);
    }
}