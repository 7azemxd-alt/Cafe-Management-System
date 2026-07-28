/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagementsystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LibraryManagementSystem extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable booksTable, membersTable, loansTable;
    private DefaultTableModel booksModel, membersModel, loansModel;
    
    public LibraryManagementSystem() {
        // Frame setup
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Create main tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        // Create tabs
        tabbedPane.addTab("Dashboard", createDashboardPanel());
        tabbedPane.addTab("Books", createBooksPanel());
        tabbedPane.addTab("Members", createMembersPanel());
        tabbedPane.addTab("Loans", createLoansPanel());
        tabbedPane.addTab("Reports", createReportsPanel());
        tabbedPane.addTab("Settings", createSettingsPanel());
        
        // Add to frame
        add(tabbedPane, BorderLayout.CENTER);
        
        // Status bar
        JLabel statusLabel = new JLabel(" Ready | © 2023 Library Management System");
        statusLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setBackground(new Color(240, 240, 240));
        statusLabel.setOpaque(true);
        add(statusLabel, BorderLayout.SOUTH);
    }
    
    private JPanel createDashboardPanel() {
        JPanel dashboard = new JPanel(new BorderLayout(10, 10));
        dashboard.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JPanel header = new JPanel(new BorderLayout());
        JLabel title = new JLabel("Library Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(new EmptyBorder(0, 0, 15, 0));
        header.add(title, BorderLayout.NORTH);
        
        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        statsPanel.add(createStatCard("Total Books", "12,487", new Color(70, 130, 180)));
        statsPanel.add(createStatCard("Available Books", "8,342", new Color(60, 179, 113)));
        statsPanel.add(createStatCard("Overdue Books", "243", new Color(220, 20, 60)));
        statsPanel.add(createStatCard("Active Members", "2,158", new Color(255, 140, 0)));
        statsPanel.add(createStatCard("Active Loans", "3,854", new Color(106, 90, 205)));
        statsPanel.add(createStatCard("Today's Returns", "42", new Color(148, 0, 211)));
        
        // Recent activity
        JPanel recentPanel = new JPanel(new BorderLayout());
        recentPanel.setBorder(BorderFactory.createTitledBorder("Recent Activity"));
        recentPanel.setBackground(Color.WHITE);
        
        String[] recentColumns = {"Time", "Action", "User", "Details"};
        Object[][] recentData = {
            {"10:15 AM", "Book Returned", "John Doe", "The Great Gatsby (ID: B-1245)"},
            {"09:42 AM", "Book Checked Out", "Sarah Smith", "To Kill a Mockingbird (ID: B-7841)"},
            {"09:30 AM", "New Member Added", "Admin", "Michael Johnson (ID: M-5421)"},
            {"08:55 AM", "Book Added", "Admin", "Atomic Habits by James Clear (ID: B-9852)"},
            {"08:30 AM", "Overdue Notice Sent", "System", "15 members notified"}
        };
        
        JTable recentTable = new JTable(recentData, recentColumns);
        recentTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        recentTable.setRowHeight(25);
        recentTable.setEnabled(false);
        recentPanel.add(new JScrollPane(recentTable), BorderLayout.CENTER);
        
        // Add to dashboard
        dashboard.add(header, BorderLayout.NORTH);
        dashboard.add(statsPanel, BorderLayout.CENTER);
        dashboard.add(recentPanel, BorderLayout.SOUTH);
        
        return dashboard;
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            new EmptyBorder(15, 15, 15, 15)
        ));
        card.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(Color.GRAY);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(color);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createBooksPanel() {
        JPanel booksPanel = new JPanel(new BorderLayout(10, 10));
        booksPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header with search and buttons
        JPanel header = new JPanel(new BorderLayout(10, 10));
        JLabel title = new JLabel("Book Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton addButton = new JButton("Add Book");
        JButton editButton = new JButton("Edit Book");
        JButton deleteButton = new JButton("Delete Book");
        
        // Style buttons
        for (JButton btn : new JButton[]{addButton, editButton, deleteButton}) {
            btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            btn.setFocusPainted(false);
        }
        addButton.setBackground(new Color(50, 150, 50));
        addButton.setForeground(Color.WHITE);
        editButton.setBackground(new Color(70, 130, 180));
        editButton.setForeground(Color.WHITE);
        deleteButton.setBackground(new Color(220, 60, 60));
        deleteButton.setForeground(Color.WHITE);
        
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        
        // Search panel
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        JTextField searchField = new JTextField(25);
        JButton searchButton = new JButton("Search");
        searchButton.setBackground(new Color(100, 100, 200));
        searchButton.setForeground(Color.WHITE);
        
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Books"));
        
        header.add(title, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);
        
        // Table setup
        String[] columns = {"ID", "Title", "Author", "ISBN", "Category", "Status", "Location"};
        Object[][] data = {
            {"B-1245", "The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", "Fiction", "Available", "Fiction A-12"},
            {"B-7841", "To Kill a Mockingbird", "Harper Lee", "9780061120084", "Fiction", "On Loan", "Fiction B-7"},
            {"B-9852", "Atomic Habits", "James Clear", "9780735211292", "Self-Help", "Available", "Self-Help C-3"},
            {"B-5421", "1984", "George Orwell", "9780451524935", "Science Fiction", "Available", "Sci-Fi D-9"},
            {"B-3652", "The Hobbit", "J.R.R. Tolkien", "9780547928227", "Fantasy", "On Loan", "Fantasy E-5"}
        };
        
        booksModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        booksTable = new JTable(booksModel);
        booksTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        booksTable.setRowHeight(30);
        booksTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        booksTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        // Add components
        booksPanel.add(header, BorderLayout.NORTH);
        booksPanel.add(searchPanel, BorderLayout.CENTER);
        booksPanel.add(new JScrollPane(booksTable), BorderLayout.SOUTH);
        
        return booksPanel;
    }
    
    private JPanel createMembersPanel() {
        JPanel membersPanel = new JPanel(new BorderLayout(10, 10));
        membersPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JLabel title = new JLabel("Member Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        
        // Table setup
        String[] columns = {"ID", "Name", "Email", "Phone", "Membership", "Books Loaned", "Status"};
        Object[][] data = {
            {"M-1001", "John Doe", "john@example.com", "(555) 123-4567", "Premium", "2", "Active"},
            {"M-1002", "Jane Smith", "jane@example.com", "(555) 987-6543", "Standard", "0", "Active"},
            {"M-1003", "Robert Johnson", "rob@example.com", "(555) 456-7890", "Premium", "4", "Active"},
            {"M-1004", "Emily Davis", "emily@example.com", "(555) 321-6547", "Standard", "1", "Inactive"},
            {"M-1005", "Michael Wilson", "mike@example.com", "(555) 789-0123", "Premium", "3", "Active"}
        };
        
        membersModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        membersTable = new JTable(membersModel);
        membersTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        membersTable.setRowHeight(30);
        membersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        membersTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton addButton = new JButton("Add Member");
        JButton editButton = new JButton("Edit Member");
        JButton deleteButton = new JButton("Delete Member");
        
        // Style buttons
        for (JButton btn : new JButton[]{addButton, editButton, deleteButton}) {
            btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            btn.setFocusPainted(false);
        }
        addButton.setBackground(new Color(50, 150, 50));
        addButton.setForeground(Color.WHITE);
        editButton.setBackground(new Color(70, 130, 180));
        editButton.setForeground(Color.WHITE);
        deleteButton.setBackground(new Color(220, 60, 60));
        deleteButton.setForeground(Color.WHITE);
        
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        
        // Add components
        membersPanel.add(title, BorderLayout.NORTH);
        membersPanel.add(new JScrollPane(membersTable), BorderLayout.CENTER);
        membersPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return membersPanel;
    }
    
    private JPanel createLoansPanel() {
        JPanel loansPanel = new JPanel(new BorderLayout(10, 10));
        loansPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JLabel title = new JLabel("Loan Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        
        // Action buttons
        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        
        JPanel issuePanel = new JPanel(new BorderLayout());
        issuePanel.setBorder(BorderFactory.createTitledBorder("Issue Book"));
        JButton issueButton = new JButton("New Loan");
        issueButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        issueButton.setBackground(new Color(70, 130, 180));
        issueButton.setForeground(Color.WHITE);
        issueButton.setPreferredSize(new Dimension(150, 50));
        issuePanel.add(issueButton, BorderLayout.CENTER);
        
        JPanel returnPanel = new JPanel(new BorderLayout());
        returnPanel.setBorder(BorderFactory.createTitledBorder("Return Book"));
        JButton returnButton = new JButton("Return Item");
        returnButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        returnButton.setBackground(new Color(60, 179, 113));
        returnButton.setForeground(Color.WHITE);
        returnButton.setPreferredSize(new Dimension(150, 50));
        returnPanel.add(returnButton, BorderLayout.CENTER);
        
        actionPanel.add(issuePanel);
        actionPanel.add(returnPanel);
        
        // Table setup
        String[] columns = {"Loan ID", "Book ID", "Book Title", "Member ID", "Member Name", "Issue Date", "Due Date", "Status"};
        Object[][] data = {
            {"L-1001", "B-1245", "The Great Gatsby", "M-1001", "John Doe", "2023-05-15", "2023-06-15", "Active"},
            {"L-1002", "B-3652", "The Hobbit", "M-1005", "Michael Wilson", "2023-05-20", "2023-06-20", "Active"},
            {"L-1003", "B-7841", "To Kill a Mockingbird", "M-1003", "Robert Johnson", "2023-04-28", "2023-05-28", "Overdue"},
            {"L-1004", "B-5421", "1984", "M-1002", "Jane Smith", "2023-05-18", "2023-06-18", "Active"},
            {"L-1005", "B-9852", "Atomic Habits", "M-1001", "John Doe", "2023-05-10", "2023-06-10", "Active"}
        };
        
        loansModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        loansTable = new JTable(loansModel);
        loansTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loansTable.setRowHeight(30);
        loansTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loansTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        // Add components
        loansPanel.add(title, BorderLayout.NORTH);
        loansPanel.add(actionPanel, BorderLayout.CENTER);
        loansPanel.add(new JScrollPane(loansTable), BorderLayout.SOUTH);
        
        return loansPanel;
    }
    
    private JPanel createReportsPanel() {
        JPanel reportsPanel = new JPanel(new BorderLayout(10, 10));
        reportsPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel title = new JLabel("Reports & Analytics");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        
        // Report options
        JPanel reportOptions = new JPanel(new GridLayout(3, 2, 15, 15));
        
        String[] reports = {
            "Inventory Report", "Overdue Books", 
            "Member Activity", "Popular Titles", 
            "Loan History", "Financial Summary"
        };
        
        for (String report : reports) {
            JButton btn = new JButton(report);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btn.setBackground(new Color(100, 100, 200));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            reportOptions.add(btn);
        }
        
        // Date range panel
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        datePanel.setBorder(BorderFactory.createTitledBorder("Date Range"));
        datePanel.add(new JLabel("From:"));
        datePanel.add(new JTextField(10));
        datePanel.add(new JLabel("To:"));
        datePanel.add(new JTextField(10));
        datePanel.add(new JButton("Apply"));
        
        // Add components
        reportsPanel.add(title, BorderLayout.NORTH);
        reportsPanel.add(reportOptions, BorderLayout.CENTER);
        reportsPanel.add(datePanel, BorderLayout.SOUTH);
        
        return reportsPanel;
    }
    
    private JPanel createSettingsPanel() {
        JPanel settingsPanel = new JPanel(new BorderLayout(10, 10));
        settingsPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel title = new JLabel("System Settings");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        
        // Settings options
        JPanel optionsPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] settings = {
            "Loan Policies", "Fine Calculation", "User Accounts", 
            "Database Management", "System Preferences", "Backup & Restore"
        };
        
        for (String setting : settings) {
            JButton btn = new JButton(setting);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            optionsPanel.add(btn);
        }
        
        // Admin panel
        JPanel adminPanel = new JPanel(new BorderLayout());
        adminPanel.setBorder(BorderFactory.createTitledBorder("Administrator Tools"));
        JButton userMgmtButton = new JButton("User Management");
        userMgmtButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        userMgmtButton.setBackground(new Color(70, 70, 70));
        userMgmtButton.setForeground(Color.WHITE);
        adminPanel.add(userMgmtButton);
        
        // Add components
        settingsPanel.add(title, BorderLayout.NORTH);
        settingsPanel.add(optionsPanel, BorderLayout.CENTER);
        settingsPanel.add(adminPanel, BorderLayout.SOUTH);
        
        return settingsPanel;
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            LibraryManagementSystem system = new LibraryManagementSystem();
            system.setVisible(true);
        });
    }
}