import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;

public class LibraryManagementGUI extends JFrame {
    private UserManager userManager;
    private BookManager bookManager;
    private ActivityLogger activityLogger;
    private User currentUser;
    
    // Main panels
    private JPanel mainPanel;
    private JPanel loginPanel;
    private JPanel registerPanel;
    private JPanel userPanel;
    private JPanel adminPanel;
    private JPanel librarianPanel;
    
    // Card layout for switching between panels
    private CardLayout cardLayout;
    
    // Colors
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SECONDARY_COLOR = new Color(41, 128, 185);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color LIGHT_GRAY = new Color(236, 240, 241);
    private static final Color DARK_GRAY = new Color(52, 73, 94);
    
    public LibraryManagementGUI() {
        initializeManagers();
        setupFrame();
        createPanels();
        showLoginPanel();
    }
    
    private void initializeManagers() {
        userManager = new UserManager();
        bookManager = new BookManager();
        activityLogger = new ActivityLogger();
        
        // Initialize with default data
        initializeDefaultData();
    }
    
    private void initializeDefaultData() {
        // Add default admin and librarian accounts
        userManager.addUser(new User("admin", "Admin123", "System Administrator", UserRole.ADMIN, "admin@library.com", ""));
        userManager.addUser(new User("librarian", "Librarian123", "Library Manager", UserRole.LIBRARIAN, "librarian@library.com", ""));
        
        // Add default categories
        bookManager.addCategory("Fiction");
        bookManager.addCategory("Non-Fiction");
        bookManager.addCategory("Science");
        bookManager.addCategory("History");
        bookManager.addCategory("Technology");
        
        // Add sample books
        bookManager.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 15.99, 5));
        bookManager.addBook(new Book("1984", "George Orwell", "Fiction", 12.99, 3));
        bookManager.addBook(new Book("Clean Code", "Robert C. Martin", "Technology", 29.99, 2));
    }
    
    private void setupFrame() {
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel);
    }
    
    private void createPanels() {
        createLoginPanel();
        createRegisterPanel();
        createUserPanel();
        createAdminPanel();
        createLibrarianPanel();
        
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(registerPanel, "REGISTER");
        mainPanel.add(userPanel, "USER");
        mainPanel.add(adminPanel, "ADMIN");
        mainPanel.add(librarianPanel, "LIBRARIAN");
    }
    
    private void createLoginPanel() {
        loginPanel = new JPanel();
        loginPanel.setLayout(new BorderLayout());
        loginPanel.setBackground(Color.WHITE);
        
        // Header
        JPanel headerPanel = createHeaderPanel("Welcome to Library Management System", "Please login to continue");
        loginPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Login form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Username field
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(userLabel, gbc);
        
        JTextField userField = new JTextField(20);
        userField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(userField, gbc);
        
        // Password field
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(passLabel, gbc);
        
        JPasswordField passField = new JPasswordField(20);
        passField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(passField, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton loginButton = createStyledButton("Login", PRIMARY_COLOR);
        JButton registerButton = createStyledButton("Register", SECONDARY_COLOR);
        
        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                showMessage("Please enter both username and password", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            User user = userManager.authenticateUser(username, password);
            if (user != null) {
                currentUser = user;
                activityLogger.logActivity(user, "Login", "User logged in successfully");
                showUserPanel();
            } else {
                showMessage("Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        registerButton.addActionListener(e -> showRegisterPanel());
        
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Center the form
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(formPanel);
        
        loginPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = createFooterPanel();
        loginPanel.add(footerPanel, BorderLayout.SOUTH);
    }
    
    private void createRegisterPanel() {
        registerPanel = new JPanel();
        registerPanel.setLayout(new BorderLayout());
        registerPanel.setBackground(Color.WHITE);
        
        // Header
        JPanel headerPanel = createHeaderPanel("User Registration", "Create a new account");
        registerPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Registration form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        
        // Username field
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(userLabel, gbc);
        
        JTextField userField = new JTextField(20);
        userField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(userField, gbc);
        
        // Password field
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(passLabel, gbc);
        
        JPasswordField passField = new JPasswordField(20);
        passField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(passField, gbc);
        
        // Confirm Password field
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(confirmLabel, gbc);
        
        JPasswordField confirmField = new JPasswordField(20);
        confirmField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(confirmField, gbc);
        
        // Full Name field
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(nameLabel, gbc);
        
        JTextField nameField = new JTextField(20);
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(nameField, gbc);
        
        // Email field
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(emailLabel, gbc);
        
        JTextField emailField = new JTextField(20);
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(emailField, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton registerButton = createStyledButton("Register", SUCCESS_COLOR);
        JButton backButton = createStyledButton("Back to Login", SECONDARY_COLOR);
        
        registerButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            String confirmPassword = new String(confirmField.getPassword());
            String fullName = nameField.getText();
            String email = emailField.getText();
            
            // Basic validation
            if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty()) {
                showMessage("Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!password.equals(confirmPassword)) {
                showMessage("Passwords do not match", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (userManager.userExists(username)) {
                showMessage("Username already exists", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Create new user
            User newUser = new User(username, password, fullName, UserRole.USER, email, "");
            userManager.addUser(newUser);
            activityLogger.logActivity(newUser, "Account registered", "New user account created");
            
            showMessage("Account created successfully! You can now login.", "Success", JOptionPane.INFORMATION_MESSAGE);
            showLoginPanel();
        });
        
        backButton.addActionListener(e -> showLoginPanel());
        
        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Center the form
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(formPanel);
        
        registerPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = createFooterPanel();
        registerPanel.add(footerPanel, BorderLayout.SOUTH);
    }
    
    private void createUserPanel() {
        userPanel = new JPanel();
        userPanel.setLayout(new BorderLayout());
        userPanel.setBackground(Color.WHITE);
        
        // Header with user info
        JPanel headerPanel = createUserHeaderPanel();
        userPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Books tab
        tabbedPane.addTab("📚 Browse Books", createBooksTab());
        
        // Borrowed books tab
        tabbedPane.addTab("📖 My Borrowed Books", createBorrowedBooksTab());
        
        // Activity tab
        tabbedPane.addTab("📋 Recent Activity", createActivityTab());
        
        userPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Footer with logout
        JPanel footerPanel = createUserFooterPanel();
        userPanel.add(footerPanel, BorderLayout.SOUTH);
    }
    
    private void createAdminPanel() {
        adminPanel = new JPanel();
        adminPanel.setLayout(new BorderLayout());
        adminPanel.setBackground(Color.WHITE);
        
        // Header
        JPanel headerPanel = createUserHeaderPanel();
        adminPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Users management tab
        tabbedPane.addTab("👥 User Management", createUserManagementTab());
        
        // System logs tab
        tabbedPane.addTab("📊 System Logs", createSystemLogsTab());
        
        // Pending requests tab
        tabbedPane.addTab("⏳ Pending Requests", createPendingRequestsTab());
        
        adminPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = createUserFooterPanel();
        adminPanel.add(footerPanel, BorderLayout.SOUTH);
    }
    
    private void createLibrarianPanel() {
        librarianPanel = new JPanel();
        librarianPanel.setLayout(new BorderLayout());
        librarianPanel.setBackground(Color.WHITE);
        
        // Header
        JPanel headerPanel = createUserHeaderPanel();
        librarianPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Book management tab
        tabbedPane.addTab("📚 Book Management", createBookManagementTab());
        
        // Category management tab
        tabbedPane.addTab("🏷️ Category Management", createCategoryManagementTab());
        
        // Pending requests tab
        tabbedPane.addTab("⏳ Pending Requests", createPendingRequestsTab());
        
        librarianPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = createUserFooterPanel();
        librarianPanel.add(footerPanel, BorderLayout.SOUTH);
    }
    
    // Helper methods for creating UI components
    private JPanel createHeaderPanel(String title, String subtitle) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(subtitleLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createUserHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getName() + " (" + currentUser.getRole() + ")");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setForeground(Color.WHITE);
        
        JLabel statusLabel = new JLabel("Status: " + currentUser.getStatus());
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setForeground(Color.WHITE);
        
        panel.add(welcomeLabel, BorderLayout.NORTH);
        panel.add(statusLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFooterPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(LIGHT_GRAY);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel footerLabel = new JLabel("© 2024 Library Management System - Built with Java Swing");
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(DARK_GRAY);
        
        panel.add(footerLabel);
        return panel;
    }
    
    private JPanel createUserFooterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(LIGHT_GRAY);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton logoutButton = createStyledButton("Logout", DANGER_COLOR);
        logoutButton.addActionListener(e -> logout());
        
        panel.add(logoutButton);
        return panel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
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
    
    // Tab creation methods
    private JPanel createBooksTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);
        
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
        Object[][] data = {};
        JTable booksTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(booksTable);
        
        searchButton.addActionListener(e -> {
            String category = (String) categoryCombo.getSelectedItem();
            if ("All Categories".equals(category)) category = null;
            String searchTerm = searchField.getText();
            
            List<Book> books = bookManager.searchBooks(category, searchTerm);
            updateBooksTable(booksTable, books);
        });
        
        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBorrowedBooksTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"Book Title", "Borrow Date", "Due Date", "Status", "Actions"};
        Object[][] data = {};
        JTable borrowedTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(borrowedTable);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createActivityTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"Timestamp", "Action", "Description"};
        Object[][] data = {};
        JTable activityTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(activityTable);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createUserManagementTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"Username", "Name", "Role", "Status", "Actions"};
        Object[][] data = {};
        JTable usersTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(usersTable);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createSystemLogsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        String[] columnNames = {"Timestamp", "User", "Action", "Description"};
        Object[][] data = {};
        JTable logsTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(logsTable);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createPendingRequestsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JTabbedPane requestTabs = new JTabbedPane();
        requestTabs.addTab("Borrow Requests", new JPanel());
        requestTabs.addTab("Purchase Requests", new JPanel());
        requestTabs.addTab("Return Requests", new JPanel());
        
        panel.add(requestTabs, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createBookManagementTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JTabbedPane bookTabs = new JTabbedPane();
        bookTabs.addTab("View Books", new JPanel());
        bookTabs.addTab("Add Book", new JPanel());
        bookTabs.addTab("Edit Books", new JPanel());
        
        panel.add(bookTabs, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createCategoryManagementTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JTabbedPane categoryTabs = new JTabbedPane();
        categoryTabs.addTab("View Categories", new JPanel());
        categoryTabs.addTab("Add Category", new JPanel());
        categoryTabs.addTab("Edit Categories", new JPanel());
        
        panel.add(categoryTabs, BorderLayout.CENTER);
        return panel;
    }
    
    // Utility methods
    private void updateBooksTable(JTable table, List<Book> books) {
        // Implementation for updating the books table
    }
    
    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
    
    private void showLoginPanel() {
        cardLayout.show(mainPanel, "LOGIN");
    }
    
    private void showRegisterPanel() {
        cardLayout.show(mainPanel, "REGISTER");
    }
    
    private void showUserPanel() {
        if (currentUser.getRole() == UserRole.ADMIN) {
            cardLayout.show(mainPanel, "ADMIN");
        } else if (currentUser.getRole() == UserRole.LIBRARIAN) {
            cardLayout.show(mainPanel, "LIBRARIAN");
        } else {
            cardLayout.show(mainPanel, "USER");
        }
    }
    
    private void logout() {
        if (currentUser != null) {
            activityLogger.logActivity(currentUser, "Logout", "User logged out");
            currentUser = null;
        }
        showLoginPanel();
    }
    
    public static void main(String[] args) {
        // Use default look and feel
        
        SwingUtilities.invokeLater(() -> {
            LibraryManagementGUI gui = new LibraryManagementGUI();
            gui.setVisible(true);
        });
    }
}
