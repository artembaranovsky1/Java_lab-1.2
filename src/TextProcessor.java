import java.util.Scanner;

public class TextProcessor {
    public static void main(String[] args) {
        String originalText = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. ";

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть суфікс (заданий рядок), на який закінчується слово: ");
        String targetSuffix = scanner.nextLine();

        System.out.print("Введіть слово для вставки: ");
        String wordToInsert = scanner.nextLine();

        String regex = "(\\b\\w*" + targetSuffix + "\\b)";

        String modifiedText = originalText.replaceAll(regex, "$1 " + wordToInsert);


        System.out.println("\nТекст ДО обробки:");
        System.out.println(originalText);
        System.out.println("------------------------------------");

        System.out.println("\nТекст ПІСЛЯ обробки:");
        System.out.println(modifiedText);

        scanner.close();
    }
}