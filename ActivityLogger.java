import java.time.LocalDateTime;
import java.util.*;

public class ActivityLogger {
    private List<Activity> activities;

    public ActivityLogger() {
        this.activities = new ArrayList<>();
    }

    public void logActivity(User user, String action, String description) {
        Activity activity = new Activity(user, action, description);
        activities.add(activity);
        System.out.println("[" + activity.getFormattedTimestamp() + "] " +
                           user.getUsername() + " - " + action + ": " + description);
    }

    public void logActivity(User user, String action, String description, String details) {
        Activity activity = new Activity(user, action, description);
        activity.setDetails(details);
        activities.add(activity);
        System.out.println("[" + activity.getFormattedTimestamp() + "] " +
                           user.getUsername() + " - " + action + ": " + description +
                           (details.isEmpty() ? "" : " (" + details + ")"));
    }

    public List<Activity> getAllActivities() {
        return new ArrayList<>(activities);
    }

    public List<Activity> getUserActivities(User user) {
        List<Activity> userActivities = new ArrayList<>();
        for (Activity activity : activities) {
            if (activity.getUser().getUsername().equals(user.getUsername())) {
                userActivities.add(activity);
            }
        }
        return userActivities;
    }

    public List<Activity> getActivitiesByAction(String action) {
        List<Activity> actionActivities = new ArrayList<>();
        for (Activity activity : activities) {
            if (activity.getAction().equals(action)) {
                actionActivities.add(activity);
            }
        }
        return actionActivities;
    }

    public List<Activity> getActivitiesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        List<Activity> rangeActivities = new ArrayList<>();
        for (Activity activity : activities) {
            LocalDateTime activityTime = activity.getTimestamp();
            if (!activityTime.isBefore(startDate) && !activityTime.isAfter(endDate)) {
                rangeActivities.add(activity);
            }
        }
        return rangeActivities;
    }

    public List<Activity> getRecentActivities(int count) {
        List<Activity> recent = new ArrayList<>(activities);
        recent.sort((a1, a2) -> a2.getTimestamp().compareTo(a1.getTimestamp()));
        
        if (count >= recent.size()) {
            return recent;
        } else {
            return recent.subList(0, count);
        }
    }

    public List<Activity> getActivitiesByUserRole(UserRole role) {
        List<Activity> roleActivities = new ArrayList<>();
        for (Activity activity : activities) {
            if (activity.getUser().getRole() == role) {
                roleActivities.add(activity);
            }
        }
        return roleActivities;
    }

    public void clearOldActivities(int daysToKeep) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(daysToKeep);
        activities.removeIf(activity -> activity.getTimestamp().isBefore(cutoffDate));
    }

    public int getTotalActivityCount() {
        return activities.size();
    }

    public int getUserActivityCount(User user) {
        int count = 0;
        for (Activity activity : activities) {
            if (activity.getUser().getUsername().equals(user.getUsername())) {
                count++;
            }
        }
        return count;
    }

    public String getActivitySummary() {
        if (activities.isEmpty()) {
            return "No activities recorded.";
        }

        Map<String, Integer> actionCounts = new HashMap<>();
        Map<UserRole, Integer> roleCounts = new HashMap<>();

        for (Activity activity : activities) {
            // Count actions
            String action = activity.getAction();
            actionCounts.put(action, actionCounts.getOrDefault(action, 0) + 1);

            // Count by role
            UserRole role = activity.getUser().getRole();
            roleCounts.put(role, roleCounts.getOrDefault(role, 0) + 1);
        }

        StringBuilder summary = new StringBuilder();
        summary.append("Activity Summary:\n");
        summary.append("Total activities: ").append(activities.size()).append("\n");
        summary.append("Actions: ").append(actionCounts).append("\n");
        summary.append("By role: ").append(roleCounts).append("\n");

        return summary.toString();
    }

    public void exportActivitiesToFile(String filename) {
        System.out.println("Exporting activities to " + filename + "...");
        
        for (Activity activity : activities) {
            System.out.println(activity.toString());
        }
        
        System.out.println("Export completed.");
    }
}
