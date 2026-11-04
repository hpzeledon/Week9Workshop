public class SessionPlanner {
    public static void main(String[] args) {
// Put the exercise’s main-program statements here
        int totalMinutes = 135;
        final int BLOCK_MINUTES = 25;

        int completeBlocks = totalMinutes / BLOCK_MINUTES;

        int remainder = totalMinutes % BLOCK_MINUTES;
        System.out.println("Left over minutes: " + remainder);
        System.out.println("Total of complete blocks: " + completeBlocks);

        double sessionDuration = totalMinutes / 60.0;

        System.out.printf("Total hours: %.2f hours%n", sessionDuration);


        }
// Put static helper methods here, outside main.
}