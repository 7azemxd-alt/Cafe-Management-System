import java.time.LocalDateTime;

public class Activity {
    private User user;
    private String action;
    private String description;
    private LocalDateTime timestamp;
    private String details;
    
    public Activity(User user, String action, String description) {
        this.user = user;
        this.action = action;
        this.description = description;
        this.timestamp = LocalDateTime.now();
        this.details = "";
    }
    
    public Activity(User user, String action, String description, String details) {
        this.user = user;
        this.action = action;
        this.description = description;
        this.timestamp = LocalDateTime.now();
        this.details = details;
    }
    
    // Getters and Setters
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public String getAction() {
        return action;
    }
    
    public void setAction(String action) {
        this.action = action;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getDetails() {
        return details;
    }
    
    public void setDetails(String details) {
        this.details = details;
    }
    
    public String getFormattedTimestamp() {
        return timestamp.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    @Override
    public String toString() {
        return "Activity{" +
                "user=" + user.getUsername() +
                ", action='" + action + '\'' +
                ", description='" + description + '\'' +
                ", timestamp=" + getFormattedTimestamp() +
                ", details='" + details + '\'' +
                '}';
    }
}
