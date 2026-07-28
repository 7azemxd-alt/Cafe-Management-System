import java.awt.*;
import javax.swing.*;

public class GUITest {
    
    public static void main(String[] args) {
        // Use default look and feel
        
        // Create and show the main GUI
        SwingUtilities.invokeLater(() -> {
            SimpleGUI gui = new SimpleGUI();
            gui.setVisible(true);
            
            // Show welcome message
            JOptionPane.showMessageDialog(gui, 
                "Welcome to Library Management System!\n\n" +
                "This is a demonstration of the GUI interface.\n" +
                "Click 'Login' or 'Register' to explore the system.",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE);
        });
    }
    
    // Method to test individual components
    public static void testUserDashboard() {
        // Initialize managers
        UserManager userManager = new UserManager();
        BookManager bookManager = new BookManager();
        ActivityLogger activityLogger = new ActivityLogger();
        
        // Add sample data
        userManager.addUser(new User("testuser", "password123", "Test User", UserRole.USER, "test@example.com", ""));
        bookManager.addCategory("Fiction");
        bookManager.addBook(new Book("Sample Book", "Sample Author", "Fiction", 19.99, 5));
        
        // Create test user
        User testUser = userManager.findUser("testuser");
        
        // Create and show user dashboard
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("User Dashboard Test");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);
            
            UserDashboard dashboard = new UserDashboard(testUser, userManager, bookManager, activityLogger);
            frame.add(dashboard);
            
            frame.setVisible(true);
        });
    }
    
    // Method to test admin functionality
    public static void testAdminDashboard() {
        // Initialize managers
        UserManager userManager = new UserManager();
        BookManager bookManager = new BookManager();
        ActivityLogger activityLogger = new ActivityLogger();
        
        // Add sample data
        userManager.addUser(new User("admin", "admin123", "System Admin", UserRole.ADMIN, "admin@example.com", ""));
        userManager.addUser(new User("user1", "pass123", "Regular User", UserRole.USER, "user1@example.com", ""));
        
        // Create admin user
        User adminUser = userManager.findUser("admin");
        
        // Create and show admin dashboard
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Admin Dashboard Test");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 800);
            frame.setLocationRelativeTo(null);
            
            // For now, show a simple admin panel
            JPanel adminPanel = createSimpleAdminPanel(adminUser, userManager, bookManager, activityLogger);
            frame.add(adminPanel);
            
            frame.setVisible(true);
        });
    }
    
    // Simple admin panel for testing
    private static JPanel createSimpleAdminPanel(User admin, UserManager um, BookManager bm, ActivityLogger al) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        // Header
        JLabel headerLabel = new JLabel("Admin Dashboard - " + admin.getName());
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        // Content
        JTabbedPane tabs = new JTabbedPane();
        
        // Users tab
        JPanel usersPanel = new JPanel(new BorderLayout());
        JTable usersTable = new JTable();
        usersTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"admin", "System Admin", "ADMIN", "Active"},
                {"user1", "Regular User", "USER", "Active"}
            },
            new String [] {
                "Username", "Name", "Role", "Status"
            }
        ));
        usersPanel.add(new JScrollPane(usersTable), BorderLayout.CENTER);
        tabs.addTab("Users", usersPanel);
        
        // Logs tab
        JPanel logsPanel = new JPanel(new BorderLayout());
        JTextArea logsArea = new JTextArea();
        logsArea.setText("System Logs:\n- Admin logged in\n- User1 registered\n- System initialized");
        logsArea.setEditable(false);
        logsPanel.add(new JScrollPane(logsArea), BorderLayout.CENTER);
        tabs.addTab("Logs", logsPanel);
        
        panel.add(tabs, BorderLayout.CENTER);
        
        // Footer
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> System.exit(0));
        JPanel footerPanel = new JPanel();
        footerPanel.add(logoutButton);
        panel.add(footerPanel, BorderLayout.SOUTH);
        
        return panel;
    }
}
