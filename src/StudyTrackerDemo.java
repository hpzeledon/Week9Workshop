
public class StudyTrackerDemo {

    public static void main(String[] args) {

        StudyTracker ana = new StudyTracker("Ana");
        StudyTracker ben = new StudyTracker("Ben");

        System.out.println("Ana session (25): " + ana.addSession(25));
        System.out.println("Ana session (35): " + ana.addSession(35));
        System.out.println("Ana session (-5): " + ana.addSession(-5));

        System.out.println("Ben session (20): " + ben.addSession(20));

        System.out.println();

        System.out.println(ana.getName() + " total: " + ana.getTotalMinutes());
        System.out.println(ben.getName() + " total: " + ben.getTotalMinutes());

        System.out.println();

        System.out.println("Ana reached goal: " + ana.hasReachedGoal(60));
        System.out.println("Ben reached goal: " + ben.hasReachedGoal(60));

        System.out.println();

        System.out.println("Ana session (0): " + ana.addSession(0));
        System.out.println("Ana session (121): " + ana.addSession(121));
        System.out.println("Ana final total: " + ana.getTotalMinutes());
    }
}
