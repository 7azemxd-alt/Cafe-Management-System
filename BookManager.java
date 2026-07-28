import java.util.*;

public class BookManager {
    private List<Book> books;
    private List<String> categories;
    private Map<String, List<Book>> booksByCategory;

    public BookManager() {
        this.books = new ArrayList<>();
        this.categories = new ArrayList<>();
        this.booksByCategory = new HashMap<>();
    }

    public void addCategory(String category) {
        if (!categories.contains(category)) {
            categories.add(category);
            booksByCategory.put(category, new ArrayList<>());
        }
    }

    public void removeCategory(String category) {
        categories.remove(category);
        booksByCategory.remove(category);
    }

    public void editCategory(String oldName, String newName) {
        if (categories.contains(oldName)) {
            int index = categories.indexOf(oldName);
            categories.set(index, newName);
            
            List<Book> booksInCategory = booksByCategory.remove(oldName);
            if (booksInCategory != null) {
                booksByCategory.put(newName, booksInCategory);
                for (Book book : booksInCategory) {
                    book.setCategory(newName);
                }
            }
        }
    }

    public List<String> getCategories() {
        return new ArrayList<>(categories);
    }

    public boolean categoryExists(String category) {
        return categories.contains(category);
    }

    public void addBook(Book book) {
        books.add(book);
        String category = book.getCategory();
        if (!booksByCategory.containsKey(category)) {
            addCategory(category);
        }
        booksByCategory.get(category).add(book);
    }

    public void removeBook(String title) {
        Book bookToRemove = null;
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                bookToRemove = book;
                break;
            }
        }
        
        if (bookToRemove != null) {
            books.remove(bookToRemove);
            String category = bookToRemove.getCategory();
            if (booksByCategory.containsKey(category)) {
                booksByCategory.get(category).remove(bookToRemove);
            }
        }
    }

    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> findBooksByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> findBooksByCategory(String category) {
        return new ArrayList<>(booksByCategory.getOrDefault(category, new ArrayList<>()));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.getAvailableCopies() > 0) {
                available.add(book);
            }
        }
        return available;
    }

    public List<Book> searchBooks(String category, String searchTerm) {
        List<Book> results = new ArrayList<>();
        
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            // If no search term, return all books in category
            if (category == null) {
                return getAllBooks();
            } else {
                return findBooksByCategory(category);
            }
        }
        
        searchTerm = searchTerm.toLowerCase().trim();
        
        for (Book book : books) {
            // If category is specified, check if book matches category
            if (category != null && !book.getCategory().equals(category)) {
                continue;
            }
            
            // Check if book matches search term
            if (book.getTitle().toLowerCase().contains(searchTerm) ||
                book.getAuthor().toLowerCase().contains(searchTerm) ||
                book.getCategory().toLowerCase().contains(searchTerm)) {
                results.add(book);
            }
        }
        
        return results;
    }

    public void updateBookPrice(String title, double newPrice) {
        Book book = findBookByTitle(title);
        if (book != null) {
            book.setPrice(newPrice);
        }
    }

    public void updateBookAvailability(String title, int availableCopies) {
        Book book = findBookByTitle(title);
        if (book != null) {
            book.setAvailableCopies(availableCopies);
        }
    }

    public int getTotalBookCount() {
        return books.size();
    }

    public int getTotalCopyCount() {
        int total = 0;
        for (Book book : books) {
            total += book.getTotalCopies();
        }
        return total;
    }

    public int getAvailableCopyCount() {
        int total = 0;
        for (Book book : books) {
            total += book.getAvailableCopies();
        }
        return total;
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Book book : books) {
            total += book.getTotalCopies() * book.getPrice();
        }
        return total;
    }

    public double getAvailableInventoryValue() {
        double total = 0;
        for (Book book : books) {
            total += book.getAvailableCopies() * book.getPrice();
        }
        return total;
    }

    public Map<String, Integer> getCategoryStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        for (String category : categories) {
            stats.put(category, booksByCategory.get(category).size());
        }
        return stats;
    }

    public List<Book> getLowStockBooks(int threshold) {
        List<Book> lowStock = new ArrayList<>();
        for (Book book : books) {
            if (book.getAvailableCopies() <= threshold) {
                lowStock.add(book);
            }
        }
        return lowStock;
    }

    public String getBookStatistics() {
        StringBuilder stats = new StringBuilder();
        stats.append("Book Statistics:\n");
        stats.append("Total books: ").append(getTotalBookCount()).append("\n");
        stats.append("Total copies: ").append(getTotalCopyCount()).append("\n");
        stats.append("Available copies: ").append(getAvailableCopyCount()).append("\n");
        stats.append("Total inventory value: $").append(String.format("%.2f", getTotalInventoryValue())).append("\n");
        stats.append("Available inventory value: $").append(String.format("%.2f", getAvailableInventoryValue())).append("\n");
        
        // Category breakdown
        Map<String, Integer> categoryStats = getCategoryStatistics();
        stats.append("Books by category:\n");
        for (Map.Entry<String, Integer> entry : categoryStats.entrySet()) {
            stats.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        
        return stats.toString();
    }

    public void updateBookPrices(double percentageChange) {
        for (Book book : books) {
            double newPrice = book.getPrice() * (1 + percentageChange / 100.0);
            book.setPrice(newPrice);
        }
    }

    public void addCopiesToBook(String title, int additionalCopies) {
        Book book = findBookByTitle(title);
        if (book != null) {
            book.setTotalCopies(book.getTotalCopies() + additionalCopies);
            book.setAvailableCopies(book.getAvailableCopies() + additionalCopies);
        }
    }

    public boolean isBookAvailable(String title) {
        Book book = findBookByTitle(title);
        return book != null && book.getAvailableCopies() > 0;
    }

    public void exportBookCatalog(String filename) {
        System.out.println("Exporting book catalog to " + filename + "...");
        
        for (Book book : books) {
            System.out.println(book.toString());
        }
        
        System.out.println("Export completed.");
    }
}
