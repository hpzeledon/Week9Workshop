public class SavingsTarget {
    public static void main(String[] args) {
        int target = 0;
                int weeklyDeposit = 7;
                int balance = 0;
                int week = 0;

                while(balance < target){
                    balance += weeklyDeposit;
                    week ++;
                    System.out.println("Week " + week + ": " + balance);
                }
                System.out.println("Total weeks: " + week);
    }
}
