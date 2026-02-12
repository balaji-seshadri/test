package main.java1.Java8Durga;
import java.util.*;
import java.util.stream.*;

public class Streams {
    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        list.add("Balaji");
        list.add("Amma");
        list.add("Aunty");
        list.add("Appa");
        //Stream s = list.stream().filter(s1->s1.startsWith("A"));
        //String key = (String) s.map(s1->s1).collect(Collectors.joining(","));
        //List<String> key = (List<String>) s.map(s1->s1).collect(Collectors.toList());
        //String key = (String) s.map(e->e+"55").collect(Collectors.joining(","));
        //String key = (String) s.filter(e->e.equals("Aunty")).collect(Collectors.joining(","));
        //List<String> key = list.stream().filter(e-> e.length()>=5).map(s->s.toUpperCase()).collect(Collectors.toList());
        long key = list.stream().filter(e-> e.length()>=5).map(s->s.toUpperCase()).collect(Collectors.toList()).stream().count();
        System.out.println(key);
    }
}