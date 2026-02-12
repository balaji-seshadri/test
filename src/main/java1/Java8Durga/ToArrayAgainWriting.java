package main.java1.Java8Durga;

import java.util.HashSet;
import java.util.Set;
public class ToArrayAgainWriting {
    public static void main(String[] args) {
        Set<String> s1 = new HashSet<>();
        s1.add("Balaji");
        s1.add("Amma");
        s1.add("Aunty");
        s1.add("Appa");
        String[] s2 =s1.stream().toArray(String[]::new);
        for(String s3:s2) {
            System.out.print(s3+" ");
        }
    }
}