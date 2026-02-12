package main.java1.te.others;

public class Java17SwitchCaseExpressionsNOTFORJAVA8QUESTIONS {

    public static void main(String[] args) {

        switchCaseEarlierWithInstanceOf();
        switchCaseInJava17WithArrowCase();


    }
    private static void switchCaseEarlierWithInstanceOf() {
        String var="earlier, Before Java 17";
        switch(var){
            case "earlier": {
                System.out.println("earlier");
                break;
            }
            case "ssssssssssss": {
                System.out.println("ssssssssssss");
                break;
            }
            default:{
                System.out.println("defaultBeforeJava17");
            }
        }
    }


    private static void switchCaseInJava17WithArrowCase() {

        Object var= (Object) 1;
//        switch(var){
//            case String s -> System.out.println("earlier");
//            case Integer i -> System.out.println("ASSHOLE FUCKER HCLTECH THIS IS AN INTEGER");
//            default -> System.out.println("default17");
//        }

    }

}
