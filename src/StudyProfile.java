import java.util.Scanner;
public class StudyProfile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Study minutes: ");
        int minutes =  input.nextInt();
        input.nextLine();
        System.out.print("Enter your Full Name: ");
        String fullName = input.nextLine().trim();
        if (fullName.isEmpty()) {
           System.out.println("Invalid Name");
        }
        else {
            System.out.println("Your Full Name is: " + fullName);
            System.out.println("Your Uppercase name is: " + fullName.toUpperCase());
            System.out.println("Study Minutes: " + minutes);
            System.out.println("First Character: " + fullName.charAt(0));
        }

    }
}
