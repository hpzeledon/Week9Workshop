
import java.util.Scanner;

public class PlayerConsistency {

    public static double average(int[] scores) {
        int total = 0;

        for (int score : scores) {
            total += score;
        }
        return (double) total / scores.length;
    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] scores = new int[7];
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Game " + (i + 1) + " points: ");
            scores[i] = input.nextInt();
        }
        double avg = average(scores);
        int aboveAverage = 0;
        System.out.printf("Average: %.2f%n", avg);

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > avg) {
                System.out.println("Game " + (i + 1) + ": " + scores[i]);
                aboveAverage++;
            }
        }
        if (aboveAverage == 0) {
            System.out.println("No games above average");
        }
        System.out.println("Games above average: " + aboveAverage);

        if (aboveAverage >= 4) {
            System.out.println("Consistent performance");
        } else {
            System.out.println("Needs more consistency");
        }

        input.close();
    }
}
