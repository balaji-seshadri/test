package main.java1.te.others;

public class Java21SwitchCaseExpressionNOTFORJAVA8QUESTIONS {
   public static void main(String[] args) {
       String day = "Monday";
       method1(day);

   }
    private static void method1(String day)
    {
        // Switch expression with multiple labels
        String typeOfDay = switch (day) {
            case "Monday", "Tuesday" -> "Start of the week";
            case "Wednesday", "Thursday" -> "Midweek";
            case "Friday" -> "Almost weekend";
            case "Saturday", "Sunday" -> "Weekend";
            default -> "Invalid day";
        };
    }

}