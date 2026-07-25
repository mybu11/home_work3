import java.util.Scanner;

public class AnagramSortChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String firstWord = scanner.next();
        String secondWord = scanner.next();

        char[] firstLetters = firstWord.toCharArray();
        char[] secondLetters = secondWord.toCharArray();

        sortLetters(firstLetters);
        sortLetters(secondLetters);

        String sortedFirst = new String(firstLetters);
        String sortedSecond = new String(secondLetters);

        if (sortedFirst.equals(sortedSecond)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
    public static void sortLetters(char[] letters) {
        int length = letters.length;
        for (int i = 0; i < length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < length - 1 - i; j++) {
                if (letters[j] > letters[j + 1]) {
                    char temporary = letters[j];
                    letters[j] = letters[j + 1];
                    letters[j + 1] = temporary;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
