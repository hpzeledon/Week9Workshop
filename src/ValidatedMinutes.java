import java.util.Scanner;

public class ValidatedMinutes {
    public static void main(String[] args) {



        Scanner input = new Scanner(System.in);
        boolean accepted = false;

        while (!accepted) {

        System.out.print("Enter study minutes: ");
        String text = input.nextLine().trim();

        try {
            int minutes = Integer.parseInt(text);
            if (minutes >= 1 && minutes <= 120) {
                System.out.println("Accepted: " + minutes);
                accepted = true;
            } else {
                System.out.println("Use 1 through 120");
            }

        } catch (NumberFormatException ex) {
            System.out.println("Enter a whole number");
        } }
    }
}