package main.java1.com.TE;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AGenderCounter {


    public static void main(String[] args) {

        List<GenderDivideRecordClass> genderDivideRecordClass  = List.of(
                new GenderDivideRecordClass("KovilAunty", "equal to a 1000 men"),
                new GenderDivideRecordClass("Balaji", "Male"),
                new GenderDivideRecordClass("Amma", "Female"),
                new GenderDivideRecordClass("Appa", "Male")
        );

Map<Boolean,Long> finalCount = genderDivideRecordClass.stream()
        .filter(e->e.gender()!=null)
        .collect(
            Collectors.partitioningBy(
                    e->e.gender().equals("Male")||e.gender().equals("equal to a 1000 Men"),
                    Collectors.counting()
        )
);
        System.out.println("Male Count is :" + finalCount.get(true));
        System.out.println("Female Count is :" + finalCount.get(false));

    }
}
