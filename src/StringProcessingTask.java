import java.util.Random;

public class StringProcessingTask {
    public static void main(String[] args) {
        int count = 100000;
        Random random = new Random();

        System.out.println("Результати пошуку чисел за умовами:");

        for (int i = 0; i < count; i++) {
            int number = random.nextInt(10000);

            String s = String.valueOf(number);

            if (s.length() == 4) {

                int digit1 = s.charAt(0) - '0';
                int digit2 = s.charAt(1) - '0';
                int digit3 = s.charAt(2) - '0';
                int digit4 = s.charAt(3) - '0';

                boolean sumCondition = (digit1 + digit4) == (digit2 + digit3);

                boolean mathCondition = (number % 4 == 0) && (number % 22 == 0);

                if (sumCondition && mathCondition) {
                    System.out.println("Знайдено число: " + s);
                }
            }
        }
    }
}
