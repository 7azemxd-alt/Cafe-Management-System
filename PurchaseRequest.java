import java.time.LocalDateTime;

public class PurchaseRequest {
    private User user;
    private Book book;
    private LocalDateTime requestDate;
    private RequestStatus status;
    private LocalDateTime processedDate;
    private User processedBy;
    private double finalPrice;
    
    public PurchaseRequest(User user, Book book) {
        this.user = user;
        this.book = book;
        this.requestDate = LocalDateTime.now();
        this.status = RequestStatus.PENDING;
        this.processedDate = null;
        this.processedBy = null;
        this.finalPrice = book.getPrice();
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
    
    public double getFinalPrice() {
        return finalPrice;
    }
    
    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }
    
    // Business logic methods
    public void approve(User approver) {
        this.status = RequestStatus.APPROVED;
        this.processedDate = LocalDateTime.now();
        this.processedBy = approver;
        
        // Update book availability
        this.book.purchaseCopy();
    }
    
    public void decline(User decliner) {
        this.status = RequestStatus.DECLINED;
        this.processedDate = LocalDateTime.now();
        this.processedBy = decliner;
    }
    
    public boolean isPending() {
        return status == RequestStatus.PENDING;
    }
    
    public boolean isApproved() {
        return status == RequestStatus.APPROVED;
    }
    
    public boolean isDeclined() {
        return status == RequestStatus.DECLINED;
    }
    
    @Override
    public String toString() {
        return "PurchaseRequest{" +
                "user=" + user.getUsername() +
                ", book=" + book.getTitle() +
                ", price=$" + finalPrice +
                ", status=" + status +
                ", requestDate=" + requestDate +
                '}';
    }
}
