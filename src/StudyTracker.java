public class StudyTracker {

    private String name;
    private int totalMinutes;

    public StudyTracker(String name) {
        this.name = name.trim();
        this.totalMinutes = 0;
    }

    public boolean addSession(int minutes) {
        if (minutes < 1 || minutes > 120) {
            return false;
        }

        totalMinutes += minutes;
        return true;
    }

    public String getName() {
        return name;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public boolean hasReachedGoal(int goal) {
        return totalMinutes >= goal;
    }
}
