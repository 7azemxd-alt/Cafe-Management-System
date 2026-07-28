import java.time.LocalDateTime;

public class ReturnRequest {
    private User user;
    private Book book;
    private LocalDateTime requestDate;
    private RequestStatus status;
    private LocalDateTime processedDate;
    private User processedBy;
    private boolean isOverdue;
    private String notes;
    
    public ReturnRequest(User user, Book book) {
        this.user = user;
        this.book = book;
        this.requestDate = LocalDateTime.now();
        this.status = RequestStatus.PENDING;
        this.processedDate = null;
        this.processedBy = null;
        this.isOverdue = false;
        this.notes = "";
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
    
    public LocalDateTime getRequestDate() {
        return requestDate;
    }
    
    public void setRequestDate(LocalDateTime requestDate) {
        this.requestDate = requestDate;
    }
    
    public RequestStatus getStatus() {
        return status;
    }
    
    public void setStatus(RequestStatus status) {
        this.status = status;
    }
    
    public LocalDateTime getProcessedDate() {
        return processedDate;
    }
    
    public void setProcessedDate(LocalDateTime processedDate) {
        this.processedDate = processedDate;
    }
    
    public User getProcessedBy() {
        return processedBy;
    }
    
    public void setProcessedBy(User processedBy) {
        this.processedBy = processedBy;
    }
    
    public boolean isOverdue() {
        return isOverdue;
    }
    
    public void setOverdue(boolean overdue) {
        isOverdue = overdue;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    // Business logic methods
    public void process(User processor, boolean overdue) {
        this.status = RequestStatus.COMPLETED;
        this.processedDate = LocalDateTime.now();
        this.processedBy = processor;
        this.isOverdue = overdue;
        
        if (overdue) {
            this.notes = "Book returned overdue";
        } else {
            this.notes = "Book returned on time";
        }
        
        // Update book availability
        this.book.returnCopy();
    }
    
    public void decline(User decliner, String reason) {
        this.status = RequestStatus.DECLINED;
        this.processedDate = LocalDateTime.now();
        this.processedBy = decliner;
        this.notes = reason;
    }
    
    public boolean isPending() {
        return status == RequestStatus.PENDING;
    }
    
    public boolean isCompleted() {
        return status == RequestStatus.COMPLETED;
    }
    
    public boolean isDeclined() {
        return status == RequestStatus.DECLINED;
    }
    
    @Override
    public String toString() {
        return "ReturnRequest{" +
                "user=" + user.getUsername() +
                ", book=" + book.getTitle() +
                ", status=" + status +
                ", overdue=" + isOverdue +
                ", requestDate=" + requestDate +
                '}';
    }
}
