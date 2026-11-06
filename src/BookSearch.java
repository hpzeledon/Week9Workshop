
import java.util.Scanner;

public class BookSearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] codes = {"CS101", "JAVA1", "WEB20", "JAVA1"};

        System.out.print("Enter a book code: ");
        String requested = input.nextLine().trim();

        if (requested.isEmpty()) {
            System.out.println("Enter a code");
        } else {
            int foundIndex = -1;

            for (int i = 0; i < codes.length; i++) {
                if (codes[i].equalsIgnoreCase(requested)) {
                    foundIndex = i;
                    break;
                }
            }

            if (foundIndex == -1) {
                System.out.println("Code not found");
            } else {
                System.out.println("Shelf position: " + (foundIndex + 1));
            }
        }
    }
}
