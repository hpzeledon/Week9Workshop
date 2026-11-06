
public class PracticeSummary {
    public static void main(String[] args) {

        int[] minutes = {20, 35, 15, 40, 30};
        int totalMinutes = 0;
        int qualifyingDays = 0;
        int maximum = minutes[0];
        int bestIndex = 0;
        for (int i = 0; i < minutes.length; i++) {
            totalMinutes += minutes[i];
            if (minutes[i] >= 30) {
                qualifyingDays++;
            }
            if (minutes[i] > maximum) {
                maximum = minutes[i];
                bestIndex = i;
            }
        }
        double dailyAverage = (double) totalMinutes / minutes.length;
        System.out.println("Total minutes: " + totalMinutes);
        System.out.println("Daily average: " + dailyAverage);
        System.out.println("Days with at least 30 minutes: " + qualifyingDays);
        System.out.println("Maximum minutes: " + maximum);
        System.out.println("Day of maximum: " + (bestIndex + 1));
    }
}
