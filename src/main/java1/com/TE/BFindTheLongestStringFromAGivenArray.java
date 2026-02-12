package main.java1.com.TE;

import java.util.Arrays;

public class BFindTheLongestStringFromAGivenArray {
    public static void main(String[] args) {
        String letters[]={"balaji seshadri","appa", "amma","kaliamma","kalyanasamayalsapadu"};
        String numberValue = Arrays.stream(letters).reduce((word1,word2)->word1.length()>word2.length()?word1:word2).get();
        System.out.println("numberValue is " + numberValue);
    }
}
