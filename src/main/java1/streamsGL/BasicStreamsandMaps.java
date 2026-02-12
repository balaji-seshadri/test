package main.java1.streamsGL;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BasicStreamsandMaps {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        for(int i:list){
            if(i%25==0)
                System.out.print(i+",");
        }
        System.out.println();

        List<Integer> list1 = list.stream().filter(i->i%20==0).collect(Collectors.toList());
        list1.forEach(e->System.out.print(e+","));

        System.out.println();

        for(int i:list){
           System.out.print("aaaaa " +(IntStream.of((int) (i*3.5)).sum()));
            int j = IntStream.of((int) (i*3.5)).sum();
            System.out.print(j+",");
        }
        System.out.println();
        List<Integer> list2 = list.stream().map(i->i*2).collect(Collectors.toList());
        list2.forEach(e->System.out.print(e+","));
    }
}