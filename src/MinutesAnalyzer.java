public class MinutesAnalyzer {
    public static int sum(int[] values) {
        int total = 0;

        for (int value : values) {
            total += value;
        }

        return total;
    }
    public static int countAtLeast(int[] values, int threshold) {
        int count = 0;

        for (int value : values) {
            if (value >= threshold) {
                count++;
            }
        }

        return count;
    }
    public static double average(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }

        return (double) sum(values) / values.length;
    }

    public static void main(String[] args) {

        int[] minutes = {20, 35, 15, 40, 30};

        System.out.println("Total minutes: " + sum(minutes));
        System.out.println("Days with at least 30 minutes: " + countAtLeast(minutes, 30));
        System.out.println("Average: " + average(minutes));

        int[] secondTest = {1, 2};
        System.out.println("Average of {1, 2}: " + average(secondTest));

        int[] empty = {};

        System.out.println("Empty array sum: " + sum(empty));
        System.out.println("Empty array count: " + countAtLeast(empty, 30));

        try {
            System.out.println("Empty array average: " + average(empty));
        } catch (IllegalArgumentException ex) {
            System.out.println("Expected error: " + ex.getMessage());
        }
    }
}
