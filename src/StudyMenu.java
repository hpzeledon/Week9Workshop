import java.util.Scanner;
public class StudyMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1 Focus | 2 Break | 0 Exit");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Focus Session: 25 minutes");
                    break;
                case 2:
                    System.out.println("Short Break = 5 minutes");
                    break;
                    case 0:
                    System.out.println("Goodbye");
                    break;
                    default:
                        System.out.println("Unknown Option");
                        break;
            }
        } while (choice != 0);
    }
}
