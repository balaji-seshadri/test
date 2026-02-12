package main.java1.PredicateGL;

import java.util.function.Predicate;

public class ProgramtoDisplayNamesStartingwithLetterK {
    public static void main(String[] args) {
        String names[] = {"Balaji","Padma","Appa","Amma","KovilAunty"};
        //Predicate<String> p = s-> s.startsWith("K")||s.startsWith("B");
        Predicate<Character> p = s-> s.charValue()==1||s.charValue()==2;
        System.out.println("Kovil Aunty " + p.test('\u0001'));
        System.out.println("Balaji Seshadri " + p.test('\u0002'));
        System.out.println("Kovil Aunty " + p.test('1'));
    }
}