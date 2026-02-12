package main.java1.te.others;

import java.util.HashMap;

public class CharFrequencyNOTFORJAVA8QUESTIONS {
    public static void main(String[] args) {
        String str = "programming";
        HashMap<Character, Integer> freqMap = new HashMap<>();

        for (char ch : str.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Character frequencies:");
        for (char ch : freqMap.keySet()) {
            System.out.println(ch + " : " + freqMap.get(ch));
        }


        int a = 5, b = 3;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("a = " + a + ", b = " + b);


    }
}