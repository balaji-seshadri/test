public class IfValueEqualsOneThenExit1 {
    public static void main(String[] args) {
        int[] numbers = {0, 1, 2, 35, 5, 7, 8, 52};
        int targets = 1;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targets) {
                    System.out.println(numbers[i] + numbers[j]);
                } else {
                    System.out.println("The addition of Values are " + numbers[i] + numbers[j]);
                }
            }
        }
    }
}