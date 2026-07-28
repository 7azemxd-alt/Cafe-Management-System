import java.time.LocalDateTime;

public class User {
    private String username;
    private String password;
    private String name;
    private String email;
    private String phone;
    private UserRole role;
    private int warnings;
    private int fines;
    private boolean isBanned;
    private LocalDateTime registrationDate;
    private LocalDateTime lastLoginDate;
    
    public User(String username, String password, UserRole role, String email) {
        this.username = username;
        this.password = password;
        this.name = username; // Default name is username
        this.email = email;
        this.phone = ""; // Default empty phone
        this.role = role;
        this.warnings = 0;
        this.fines = 0;
        this.isBanned = false;
        this.registrationDate = LocalDateTime.now();
        this.lastLoginDate = LocalDateTime.now();
    }
    
    public User(String username, String password, String name, UserRole role, String email) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.phone = ""; // Default empty phone
        this.role = role;
        this.warnings = 0;
        this.fines = 0;
        this.isBanned = false;
        this.registrationDate = LocalDateTime.now();
        this.lastLoginDate = LocalDateTime.now();
    }
    
    public User(String username, String password, String name, UserRole role, String email, String phone) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.warnings = 0;
        this.fines = 0;
        this.isBanned = false;
        this.registrationDate = LocalDateTime.now();
        this.lastLoginDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public UserRole getRole() {
        return role;
    }
    
    public void setRole(UserRole role) {
        this.role = role;
    }
    
    public int getWarnings() {
        return warnings;
    }
    
    public void setWarnings(int warnings) {
        this.warnings = warnings;
    }
    
    public int getFines() {
        return fines;
    }
    
    public void setFines(int fines) {
        this.fines = fines;
    }
    
    public boolean isBanned() {
        return isBanned;
    }
    
    public void setBanned(boolean banned) {
        isBanned = banned;
    }
    
    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }
    
    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }
    
    public LocalDateTime getLastLoginDate() {
        return lastLoginDate;
    }
    
    public void setLastLoginDate(LocalDateTime lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }
    
    // Business logic methods
    public void addWarning() {
        this.warnings++;
        if (this.warnings >= 3) {
            System.out.println("⚠️  Warning: User " + username + " has received 3 warnings and will be fined.");
        }
    }
    
    public void addFine(double amount) {
        this.fines++;
        if (this.fines >= 3) {
            this.isBanned = true;
            System.out.println("🚫 User " + username + " has received 3 fines and is now banned.");
        }
    }
    
    public boolean canBorrow() {
        return !isBanned && warnings < 3 && fines < 3;
    }
    
    public String getStatus() {
        if (isBanned) {
            return "🚫 BANNED";
        } else if (fines >= 3) {
            return "💰 Fined (3+)";
        } else if (warnings >= 3) {
            return "💰 Fined";
        } else if (warnings > 0) {
            return "⚠️  Warned (" + warnings + ")";
        } else {
            return "✅ Active";
        }
    }
    
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", role=" + role +
                ", warnings=" + warnings +
                ", fines=" + fines +
                ", isBanned=" + isBanned +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return username.equals(user.username);
    }
    
    @Override
    public int hashCode() {
        return username.hashCode();
    }
}
