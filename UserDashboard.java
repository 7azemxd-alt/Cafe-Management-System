import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class UserDashboard extends JPanel {
    private User currentUser;
    private UserManager userManager;
    private BookManager bookManager;
    private ActivityLogger activityLogger;
    
    private JTabbedPane tabbedPane;
    private JTable booksTable;
    private JTable borrowedTable;
    private JTable activityTable;
    
    // Colors
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    
    public UserDashboard(User user, UserManager um, BookManager bm, ActivityLogger al) {
        this.currentUser = user;
        this.userManager = um;
        this.bookManager = bm;
        this.activityLogger = al;
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        createHeader();
        createTabs();
        createFooter();
        
        refreshData();
    }
    
    private void createHeader() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getName() + " (" + currentUser.getRole() + ")");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setForeground(Color.WHITE);
        
        JLabel statusLabel = new JLabel("Status: " + currentUser.getStatus());
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setForeground(Color.WHITE);
        
        headerPanel.add(welcomeLabel, BorderLayout.NORTH);
        headerPanel.add(statusLabel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
    }
    
    private void createTabs() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Books tab
        tabbedPane.addTab("📚 Browse Books", createBooksTab());
        
        // Borrowed books tab
        tabbedPane.addTab("📖 My Borrowed Books", createBorrowedBooksTab());
        
        // Activity tab
        tabbedPane.addTab("📋 Recent Activity", createActivityTab());
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel createBooksTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JComboBox<String> categoryCombo = new JComboBox<>();
        categoryCombo.addItem("All Categories");
        for (String category : bookManager.getCategories()) {
            categoryCombo.addItem(category);
        }
        
        JTextField searchField = new JTextField(20);
        JButton searchButton = createStyledButton("Search", PRIMARY_COLOR);
        
        searchPanel.add(new JLabel("Category:"));
        searchPanel.add(categoryCombo);
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        
        // Results table
        String[] columnNames = {"Title", "Author", "Category", "Price", "Available Copies", "Actions"};
        booksTable = new JTable(new DefaultTableModel(columnNames, 0));
        booksTable.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(booksTable);
        
        searchButton.addActionListener(e -> {
            String category = (String) categoryCombo.getSelectedItem();
            if ("All Categories".equals(category)) category = null;
            String searchTerm = searchField.getText();
            
            List<Book> books = bookManager.searchBooks(category, searchTerm);
            updateBooksTable(books);
        });
        
        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBorrowedBooksTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"Book Title", "Borrow Date", "Due Date", "Status", "Actions"};
        borrowedTable = new JTable(new DefaultTableModel(columnNames, 0));
        borrowedTable.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(borrowedTable);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createActivityTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"Timestamp", "Action", "Description"};
        activityTable = new JTable(new DefaultTableModel(columnNames, 0));
        activityTable.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(activityTable);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private void createFooter() {
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(new Color(236, 240, 241));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton logoutButton = createStyledButton("Logout", DANGER_COLOR);
        logoutButton.addActionListener(e -> logout());
        
        footerPanel.add(logoutButton);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void updateBooksTable(List<Book> books) {
        DefaultTableModel model = (DefaultTableModel) booksTable.getModel();
        model.setRowCount(0);
        
        for (Book book : books) {
            Object[] row = {
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                "$" + String.format("%.2f", book.getPrice()),
                book.getAvailableCopies(),
                createActionButtons(book)
            };
            model.addRow(row);
        }
    }
    
    private JPanel createActionButtons(Book book) {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton borrowButton = new JButton("Borrow");
        borrowButton.setFont(new Font("Arial", Font.PLAIN, 12));
        borrowButton.setBackground(SUCCESS_COLOR);
        borrowButton.setForeground(Color.WHITE);
        borrowButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        JButton purchaseButton = new JButton("Buy");
        purchaseButton.setFont(new Font("Arial", Font.PLAIN, 12));
        purchaseButton.setBackground(WARNING_COLOR);
        purchaseButton.setForeground(Color.WHITE);
        purchaseButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        borrowButton.addActionListener(e -> borrowBook(book));
        purchaseButton.addActionListener(e -> purchaseBook(book));
        
        buttonPanel.add(borrowButton);
        buttonPanel.add(purchaseButton);
        
        return buttonPanel;
    }
    
    private void borrowBook(Book book) {
        if (book.getAvailableCopies() <= 0) {
            JOptionPane.showMessageDialog(this, "No copies available for borrowing.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String[] options = {"1 week", "2 weeks", "1 month", "3 months"};
        int choice = JOptionPane.showOptionDialog(this, 
            "Select borrowing duration for: " + book.getTitle(),
            "Borrow Book",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[1]);
        
        if (choice != JOptionPane.CLOSED_OPTION) {
            int days = 0;
            switch (choice) {
                case 0: days = 7; break;
                case 1: days = 14; break;
                case 2: days = 30; break;
                case 3: days = 90; break;
            }
            
            BorrowRequest request = new BorrowRequest(currentUser, book, days);
            userManager.addBorrowRequest(request);
            
            JOptionPane.showMessageDialog(this, 
                "Borrowing request submitted. Waiting for librarian/admin approval.",
                "Request Submitted",
                JOptionPane.INFORMATION_MESSAGE);
            
            activityLogger.logActivity(currentUser, "Borrow request", "Requested to borrow: " + book.getTitle());
            refreshData();
        }
    }
    
    private void purchaseBook(Book book) {
        if (book.getAvailableCopies() <= 0) {
            JOptionPane.showMessageDialog(this, "No copies available for purchase.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int choice = JOptionPane.showConfirmDialog(this,
            "Confirm purchase of '" + book.getTitle() + "' for $" + String.format("%.2f", book.getPrice()) + "?",
            "Confirm Purchase",
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            PurchaseRequest request = new PurchaseRequest(currentUser, book);
            userManager.addPurchaseRequest(request);
            
            JOptionPane.showMessageDialog(this,
                "Purchase request submitted. Waiting for librarian/admin approval.",
                "Request Submitted",
                JOptionPane.INFORMATION_MESSAGE);
            
            activityLogger.logActivity(currentUser, "Purchase request", "Requested to purchase: " + book.getTitle());
            refreshData();
        }
    }
    
    private void refreshData() {
        // Refresh borrowed books
        List<BorrowRequest> borrowedBooks = userManager.getBorrowedBooks(currentUser);
        updateBorrowedTable(borrowedBooks);
        
        // Refresh activity
        List<Activity> activities = activityLogger.getUserActivities(currentUser);
        updateActivityTable(activities);
    }
    
    private void updateBorrowedTable(List<BorrowRequest> borrowedBooks) {
        DefaultTableModel model = (DefaultTableModel) borrowedTable.getModel();
        model.setRowCount(0);
        
        for (BorrowRequest request : borrowedBooks) {
            Object[] row = {
                request.getBook().getTitle(),
                request.getRequestDate().toString(),
                request.getDueDate().toString(),
                request.getStatus().toString(),
                createReturnButton(request)
            };
            model.addRow(row);
        }
    }
    
    private JButton createReturnButton(BorrowRequest request) {
        JButton returnButton = new JButton("Return");
        returnButton.setFont(new Font("Arial", Font.PLAIN, 12));
        returnButton.setBackground(DANGER_COLOR);
        returnButton.setForeground(Color.WHITE);
        returnButton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        
        returnButton.addActionListener(e -> returnBook(request));
        
        return returnButton;
    }
    
    private void returnBook(BorrowRequest request) {
        ReturnRequest returnRequest = new ReturnRequest(currentUser, request.getBook());
        userManager.addReturnRequest(returnRequest);
        
        JOptionPane.showMessageDialog(this,
            "Return request submitted. Waiting for librarian/admin approval.",
            "Return Request Submitted",
            JOptionPane.INFORMATION_MESSAGE);
        
        activityLogger.logActivity(currentUser, "Return request", "Requested to return: " + request.getBook().getTitle());
        refreshData();
    }
    
    private void updateActivityTable(List<Activity> activities) {
        DefaultTableModel model = (DefaultTableModel) activityTable.getModel();
        model.setRowCount(0);
        
        for (Activity activity : activities) {
            Object[] row = {
                activity.getFormattedTimestamp(),
                activity.getAction(),
                activity.getDescription()
            };
            model.addRow(row);
        }
    }
    
    private void logout() {
        if (currentUser != null) {
            activityLogger.logActivity(currentUser, "Logout", "User logged out");
        }
        // This should trigger a callback to the main GUI to show login panel
        // For now, just show a message
        JOptionPane.showMessageDialog(this, "Logout functionality to be implemented", "Logout", JOptionPane.INFORMATION_MESSAGE);
    }
}
