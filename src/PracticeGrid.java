
public class PracticeGrid {
    public static void main(String[] args) {

        int[][] completed = {
                {2, 3, 1},
                {0, 4, 2},
                {3, 1, 3}
        };

        int grandTotal = 0;
        int cellCount = 0;
        int[] dayTotals = new int[completed[0].length];

        for (int row = 0; row < completed.length; row++) {
            int rowTotal = 0;

            for (int col = 0; col < completed[row].length; col++) {
                int value = completed[row][col];

                rowTotal += value;
                grandTotal += value;
                dayTotals[col] += value;
                cellCount++;
            }

            System.out.println("Student " + (row + 1) + ": " + rowTotal);
        }

        for (int day = 0; day < dayTotals.length; day++) {
            System.out.println("Day " + (day + 1) + ": " + dayTotals[day]);
        }

        double average = (double) grandTotal / cellCount;

        System.out.println("Grand total: " + grandTotal);
        System.out.printf("Average per cell: %.2f%n", average);
    }
}
