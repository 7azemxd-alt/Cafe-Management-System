import java.time.LocalDateTime;

public class Book {
    private String title;
    private String author;
    private String category;
    private double price;
    private int totalCopies;
    private int availableCopies;
    private String isbn;
    private LocalDateTime addedDate;
    private LocalDateTime lastModifiedDate;
    
    public Book(String title, String author, String category, double price, int copies) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.totalCopies = copies;
        this.availableCopies = copies;
        this.isbn = generateISBN();
        this.addedDate = LocalDateTime.now();
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public Book(String title, String author, String category, double price, int copies, String isbn) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.totalCopies = copies;
        this.availableCopies = copies;
        this.isbn = isbn;
        this.addedDate = LocalDateTime.now();
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public int getTotalCopies() {
        return totalCopies;
    }
    
    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public int getAvailableCopies() {
        return availableCopies;
    }
    
    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
        this.lastModifiedDate = LocalDateTime.now();
    }
    
    public LocalDateTime getAddedDate() {
        return addedDate;
    }
    
    public void setAddedDate(LocalDateTime addedDate) {
        this.addedDate = addedDate;
    }
    
    public LocalDateTime getLastModifiedDate() {
        return lastModifiedDate;
    }
    
    public void setLastModifiedDate(LocalDateTime lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }
    
    // Business logic methods
    public boolean isAvailable() {
        return availableCopies > 0;
    }
    
    public void borrowCopy() {
        if (availableCopies > 0) {
            availableCopies--;
            lastModifiedDate = LocalDateTime.now();
        } else {
            throw new IllegalStateException("No copies available for borrowing");
        }
    }
    
    public void returnCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
            lastModifiedDate = LocalDateTime.now();
        } else {
            throw new IllegalStateException("All copies are already available");
        }
    }
    
    public void purchaseCopy() {
        if (availableCopies > 0) {
            availableCopies--;
            totalCopies--;
            lastModifiedDate = LocalDateTime.now();
        } else {
            throw new IllegalStateException("No copies available for purchase");
        }
    }
    
    public void addCopies(int additionalCopies) {
        if (additionalCopies > 0) {
            this.totalCopies += additionalCopies;
            this.availableCopies += additionalCopies;
            this.lastModifiedDate = LocalDateTime.now();
        }
    }
    
    public double getTotalValue() {
        return totalCopies * price;
    }
    
    public double getAvailableValue() {
        return availableCopies * price;
    }
    
    private String generateISBN() {
        // Simple ISBN generation for demo purposes
        // In a real system, this would be more sophisticated
        return "ISBN-" + System.currentTimeMillis() % 1000000;
    }
    
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                ", price=$" + price +
                ", availableCopies=" + availableCopies +
                "/" + totalCopies +
                ", isbn='" + isbn + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return title.equals(book.title) && author.equals(book.author);
    }
    
    @Override
    public int hashCode() {
        return title.hashCode() + author.hashCode();
    }
}
