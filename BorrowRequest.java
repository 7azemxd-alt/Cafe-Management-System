import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class BorrowRequest {
    private User user;
    private Book book;
    private int durationDays;
    private LocalDateTime requestDate;
    private LocalDateTime dueDate;
    private RequestStatus status;
    private LocalDateTime approvedDate;
    private User approvedBy;
    
    public BorrowRequest(User user, Book book, int durationDays) {
        this.user = user;
        this.book = book;
        this.durationDays = durationDays;
        this.requestDate = LocalDateTime.now();
        this.dueDate = null; // Will be set when approved
        this.status = RequestStatus.PENDING;
        this.approvedDate = null;
        this.approvedBy = null;
    }
    
    // Getters and Setters
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Book getBook() {
        return book;
    }
    
    public void setBook(Book book) {
        this.book = book;
    }
    
    public int getDurationDays() {
        return durationDays;
    }
    
    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }
    
    public LocalDateTime getRequestDate() {
        return requestDate;
    }
    
    public void setRequestDate(LocalDateTime requestDate) {
        this.requestDate = requestDate;
    }
    
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    
    public RequestStatus getStatus() {
        return status;
    }
    
    public void setStatus(RequestStatus status) {
        this.status = status;
    }
    
    public LocalDateTime getApprovedDate() {
        return approvedDate;
    }
    
    public void setApprovedDate(LocalDateTime approvedDate) {
        this.approvedDate = approvedDate;
    }
    
    public User getApprovedBy() {
        return approvedBy;
    }
    
    public void setApprovedBy(User approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    // Business logic methods
    public void approve(User approver) {
        this.status = RequestStatus.APPROVED;
        this.approvedDate = LocalDateTime.now();
        this.approvedBy = approver;
        this.dueDate = LocalDateTime.now().plusDays(durationDays);
        
        // Update book availability
        this.book.borrowCopy();
    }
    
    public void decline(User decliner) {
        this.status = RequestStatus.DECLINED;
        this.approvedBy = decliner;
    }
    
    public boolean isOverdue() {
        if (status != RequestStatus.APPROVED || dueDate == null) {
            return false;
        }
        return LocalDateTime.now().isAfter(dueDate);
    }
    
    public long getDaysOverdue() {
        if (!isOverdue()) {
            return 0;
        }
        return ChronoUnit.DAYS.between(dueDate, LocalDateTime.now());
    }
    
    public boolean isActive() {
        return status == RequestStatus.APPROVED && !isOverdue();
    }
    
    public String getStatusDescription() {
        if (status == RequestStatus.APPROVED) {
            if (isOverdue()) {
                return "OVERDUE (" + getDaysOverdue() + " days)";
            } else {
                return "ACTIVE (Due: " + dueDate.toLocalDate() + ")";
            }
        }
        return status.toString();
    }
    
    @Override
    public String toString() {
        return "BorrowRequest{" +
                "user=" + user.getUsername() +
                ", book=" + book.getTitle() +
                ", duration=" + durationDays + " days" +
                ", status=" + status +
                ", dueDate=" + dueDate +
                '}';
    }
}
