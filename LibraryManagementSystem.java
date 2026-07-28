import java.util.*;

public class LibraryManagementSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static UserManager userManager = new UserManager();
    private static BookManager bookManager = new BookManager();
    private static ActivityLogger activityLogger = new ActivityLogger();
    private static User currentUser = null;
    
    public static void main(String[] args) {
        initializeSystem();
        
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
    }
    
    private static void initializeSystem() {
        // Initialize with default admin and librarian accounts
        userManager.addUser(new User("admin", "Admin123", "System Administrator", UserRole.ADMIN, "admin@library.com", ""));
        userManager.addUser(new User("librarian", "Librarian123", "Library Manager", UserRole.LIBRARIAN, "librarian@library.com", ""));
        
        // Initialize default categories
        bookManager.addCategory("Fiction");
        bookManager.addCategory("Non-Fiction");
        bookManager.addCategory("Science");
        bookManager.addCategory("History");
        bookManager.addCategory("Technology");
        
        // Initialize some sample books
        bookManager.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 15.99, 5));
        bookManager.addBook(new Book("1984", "George Orwell", "Fiction", 12.99, 3));
        bookManager.addBook(new Book("Clean Code", "Robert C. Martin", "Technology", 29.99, 2));
        
        System.out.println("✅ Library Management System initialized successfully!");
        System.out.println("   Default accounts:");
        System.out.println("   - Admin: admin / Admin123");
        System.out.println("   - Librarian: librarian / Librarian123");
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== Library Management System ===");
        System.out.println("1. Register a new account");
        System.out.println("2. Log in");
        System.out.println("3. Exit");
        
        int choice = InputValidator.getValidChoice("Enter your choice: ", 1, 3);
        
        switch (choice) {
            case 1:
                registerNewAccount();
                break;
            case 2:
                login();
                break;
            case 3:
                System.out.println("Thank you for using the Library Management System!");
                System.exit(0);
        }
    }
    
    private static void registerNewAccount() {
        System.out.println("\n=== User Registration ===");
        
        // Language selection
        System.out.println("Select your preferred language / اختر لغتك المفضلة:");
        System.out.println("1. English");
        System.out.println("2. العربية (Arabic)");
        int languageChoice = InputValidator.getValidChoice("Enter choice / أدخل الاختيار (1-2): ", 1, 2);
        boolean allowArabic = (languageChoice == 2);
        
        String languagePrefix = allowArabic ? "🇸🇦 " : "🇺🇸 ";
        
        // Get username with validation
        String username = InputValidator.getValidUsername(
            languagePrefix + "Enter username / أدخل اسم المستخدم: ", allowArabic);
        
        if (userManager.userExists(username)) {
            System.out.println("❌ Username already exists. Please choose another one.");
            System.out.println("   اسم المستخدم موجود بالفعل. يرجى اختيار اسم آخر.");
            return;
        }
        
        // Get password with validation
        String password = InputValidator.getValidPassword(
            languagePrefix + "Enter password / أدخل كلمة المرور: ");
        
        // Get full name with validation
        String fullName = InputValidator.getValidName(
            languagePrefix + "Enter full name / أدخل الاسم الكامل: ", allowArabic);
        
        // Get email with validation
        String email = InputValidator.getValidEmail(
            languagePrefix + "Enter email / أدخل البريد الإلكتروني: ");
        
        // Get phone number (optional)
        String phone = "";
        boolean wantPhone = InputValidator.getValidYesNo(
            languagePrefix + "Do you want to add a phone number? / هل تريد إضافة رقم هاتف؟");
        if (wantPhone) {
            phone = InputValidator.getValidPhone(
                languagePrefix + "Enter phone number / أدخل رقم الهاتف: ");
        }
        
        User newUser = new User(username, password, fullName, UserRole.USER, email, phone);
        userManager.addUser(newUser);
        
        System.out.println("✅ Account registered successfully! You can now log in.");
        System.out.println("   تم تسجيل الحساب بنجاح! يمكنك الآن تسجيل الدخول.");
        activityLogger.logActivity(newUser, "Account registered", "New user account created");
    }
    
    private static void login() {
        System.out.println("\n=== Login ===");
        
        // Language selection for login
        System.out.println("Select your preferred language / اختر لغتك المفضلة:");
        System.out.println("1. English");
        System.out.println("2. العربية (Arabic)");
        int languageChoice = InputValidator.getValidChoice("Enter choice / أدخل الاختيار (1-2): ", 1, 2);
        boolean allowArabic = (languageChoice == 2);
        
        String languagePrefix = allowArabic ? "🇸🇦 " : "🇺🇸 ";
        
        // Get username
        String username = InputValidator.getValidUsername(
            languagePrefix + "Enter username / أدخل اسم المستخدم: ", allowArabic);
        
        // Get password
        String password = InputValidator.getValidPassword(
            languagePrefix + "Enter password / أدخل كلمة المرور: ");
        
        User user = userManager.authenticateUser(username, password);
        if (user != null) {
            currentUser = user;
            System.out.println("✅ Login successful! Welcome, " + user.getName() + "!");
            System.out.println("   تم تسجيل الدخول بنجاح! مرحباً، " + user.getName() + "!");
            activityLogger.logActivity(user, "Login", "User logged in successfully");
        } else {
            System.out.println("❌ Invalid username or password. Please try again.");
            System.out.println("   اسم المستخدم أو كلمة المرور غير صحيحة. يرجى المحاولة مرة أخرى.");
        }
    }
    
    private static void showUserMenu() {
        switch (currentUser.getRole()) {
            case ADMIN:
                showAdminMenu();
                break;
            case LIBRARIAN:
                showLibrarianMenu();
                break;
            case USER:
                showRegularUserMenu();
                break;
        }
    }
    
    private static void showRegularUserMenu() {
        while (true) {
            System.out.println("\n=== User Menu ===");
            System.out.println("1. View books");
            System.out.println("2. Borrow book");
            System.out.println("3. Purchase book");
            System.out.println("4. Return book");
            System.out.println("5. View recent activity");
            System.out.println("6. Logout");
            
            int choice = InputValidator.getValidChoice("Enter your choice: ", 1, 6);
            
            switch (choice) {
                case 1:
                    viewBooks();
                    break;
                case 2:
                    borrowBook();
                    break;
                case 3:
                    purchaseBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    viewRecentActivity();
                    break;
                case 6:
                    logout();
                    return;
            }
        }
    }
    
    private static void showAdminMenu() {
        while (true) {
            System.out.println("\n=== Admin Menu ===");
            System.out.println("1. View users log");
            System.out.println("2. Manage users");
            System.out.println("3. View users status");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    viewUsersLog();
                    break;
                case 2:
                    manageUsers();
                    break;
                case 3:
                    viewUsersStatus();
                    break;
                case 4:
                    logout();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void showLibrarianMenu() {
        while (true) {
            System.out.println("\n=== Librarian Menu ===");
            System.out.println("1. Change library name");
            System.out.println("2. Manage categories");
            System.out.println("3. Manage books");
            System.out.println("4. Update book prices");
            System.out.println("5. View borrowed/purchased books");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    changeLibraryName();
                    break;
                case 2:
                    manageCategories();
                    break;
                case 3:
                    manageBooks();
                    break;
                case 4:
                    updateBookPrices();
                    break;
                case 5:
                    viewBorrowedPurchasedBooks();
                    break;
                case 6:
                    logout();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    // User menu methods
    private static void viewBooks() {
        System.out.println("\n=== View Books ===");
        System.out.println("Available categories:");
        List<String> categories = bookManager.getCategories();
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
        
        System.out.print("Select category (or 0 for all): ");
        int categoryChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        String selectedCategory = null;
        if (categoryChoice > 0 && categoryChoice <= categories.size()) {
            selectedCategory = categories.get(categoryChoice - 1);
        }
        
        System.out.print("Search by (title/author/category): ");
        String searchTerm = scanner.nextLine();
        
        List<Book> books = bookManager.searchBooks(selectedCategory, searchTerm);
        
        if (books.isEmpty()) {
            System.out.println("No books found matching your criteria.");
        } else {
            System.out.println("\nFound " + books.size() + " book(s):");
            for (Book book : books) {
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("Category: " + book.getCategory());
                System.out.println("Price: $" + book.getPrice());
                System.out.println("Available copies: " + book.getAvailableCopies());
                System.out.println("---");
            }
        }
    }
    
    private static void borrowBook() {
        System.out.println("\n=== Borrow Book ===");
        System.out.print("Enter book title to borrow: ");
        String title = scanner.nextLine();
        
        Book book = bookManager.findBookByTitle(title);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        
        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available for borrowing.");
            return;
        }
        
        System.out.println("Select borrowing duration:");
        System.out.println("1. 1 week");
        System.out.println("2. 2 weeks");
        System.out.println("3. 1 month");
        System.out.println("4. 3 months");
        System.out.print("Enter your choice: ");
        
        int durationChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        int days = 0;
        switch (durationChoice) {
            case 1: days = 7; break;
            case 2: days = 14; break;
            case 3: days = 30; break;
            case 4: days = 90; break;
            default:
                System.out.println("Invalid choice. Defaulting to 2 weeks.");
                days = 14;
        }
        
        // Create borrowing request
        BorrowRequest request = new BorrowRequest(currentUser, book, days);
        userManager.addBorrowRequest(request);
        
        System.out.println("Borrowing request submitted. Waiting for librarian/admin approval.");
        activityLogger.logActivity(currentUser, "Borrow request", "Requested to borrow: " + book.getTitle());
    }
    
    private static void purchaseBook() {
        System.out.println("\n=== Purchase Book ===");
        System.out.print("Enter book title to purchase: ");
        String title = scanner.nextLine();
        
        Book book = bookManager.findBookByTitle(title);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        
        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available for purchase.");
            return;
        }
        
        System.out.println("Book: " + book.getTitle());
        System.out.println("Price: $" + book.getPrice());
        System.out.print("Confirm purchase? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.toLowerCase().equals("y")) {
            PurchaseRequest request = new PurchaseRequest(currentUser, book);
            userManager.addPurchaseRequest(request);
            
            System.out.println("Purchase request submitted. Waiting for librarian/admin approval.");
            activityLogger.logActivity(currentUser, "Purchase request", "Requested to purchase: " + book.getTitle());
        }
    }
    
    private static void returnBook() {
        System.out.println("\n=== Return Book ===");
        List<BorrowRequest> borrowedBooks = userManager.getBorrowedBooks(currentUser);
        
        if (borrowedBooks.isEmpty()) {
            System.out.println("You haven't borrowed any books.");
            return;
        }
        
        System.out.println("Your borrowed books:");
        for (int i = 0; i < borrowedBooks.size(); i++) {
            BorrowRequest request = borrowedBooks.get(i);
            System.out.println((i + 1) + ". " + request.getBook().getTitle() + 
                             " (Due: " + request.getDueDate() + ")");
        }
        
        System.out.print("Select book to return (or 0 to cancel): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (choice > 0 && choice <= borrowedBooks.size()) {
            BorrowRequest request = borrowedBooks.get(choice - 1);
            
            ReturnRequest returnRequest = new ReturnRequest(currentUser, request.getBook());
            userManager.addReturnRequest(returnRequest);
            
            System.out.println("Return request submitted. Waiting for librarian/admin approval.");
            activityLogger.logActivity(currentUser, "Return request", "Requested to return: " + request.getBook().getTitle());
        }
    }
    
    private static void viewRecentActivity() {
        System.out.println("\n=== Recent Activity ===");
        List<Activity> activities = activityLogger.getUserActivities(currentUser);
        
        if (activities.isEmpty()) {
            System.out.println("No recent activity found.");
        } else {
            for (Activity activity : activities) {
                System.out.println(activity.getTimestamp() + " - " + activity.getAction() + ": " + activity.getDescription());
            }
        }
    }
    
    // Admin menu methods
    private static void viewUsersLog() {
        System.out.println("\n=== Users Log ===");
        List<Activity> allActivities = activityLogger.getAllActivities();
        
        if (allActivities.isEmpty()) {
            System.out.println("No activities found.");
        } else {
            for (Activity activity : allActivities) {
                System.out.println(activity.getUser().getName() + ", " + 
                                 activity.getUser().getUsername() + ", " + 
                                 activity.getAction() + ": " + activity.getDescription());
            }
        }
    }
    
    private static void manageUsers() {
        while (true) {
            System.out.println("\n=== User Management ===");
            System.out.println("1. View all users");
            System.out.println("2. Change user role");
            System.out.println("3. Fine user");
            System.out.println("4. Ban user");
            System.out.println("5. Back to admin menu");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    viewAllUsers();
                    break;
                case 2:
                    changeUserRole();
                    break;
                case 3:
                    fineUser();
                    break;
                case 4:
                    banUser();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void viewAllUsers() {
        System.out.println("\n=== All Users ===");
        List<User> users = userManager.getAllUsers();
        
        for (User user : users) {
            System.out.println("Name: " + user.getName() + ", ID: " + user.getUsername() + 
                             ", Role: " + user.getRole());
        }
    }
    
    private static void changeUserRole() {
        System.out.print("Enter username to change role: ");
        String username = scanner.nextLine();
        
        User user = userManager.findUser(username);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        
        System.out.println("Current role: " + user.getRole());
        System.out.println("New role (ADMIN/LIBRARIAN/USER): ");
        String newRoleStr = scanner.nextLine().toUpperCase();
        
        try {
            UserRole newRole = UserRole.valueOf(newRoleStr);
            userManager.changeUserRole(username, newRole);
            System.out.println("User role changed successfully.");
            activityLogger.logActivity(currentUser, "Role change", 
                                    "Changed " + username + " role to " + newRole);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid role. Please use ADMIN, LIBRARIAN, or USER.");
        }
    }
    
    private static void fineUser() {
        System.out.print("Enter username to fine: ");
        String username = scanner.nextLine();
        
        User user = userManager.findUser(username);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        
        System.out.print("Enter fine amount: $");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        userManager.addFine(user, amount);
        System.out.println("Fine applied successfully.");
        activityLogger.logActivity(currentUser, "Fine applied", 
                                "Fined " + username + " $" + amount);
    }
    
    private static void banUser() {
        System.out.print("Enter username to ban: ");
        String username = scanner.nextLine();
        
        User user = userManager.findUser(username);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        
        System.out.print("Are you sure you want to ban " + username + "? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.toLowerCase().equals("y")) {
            userManager.banUser(username);
            System.out.println("User banned successfully.");
            activityLogger.logActivity(currentUser, "User banned", "Banned user: " + username);
        }
    }
    
    private static void viewUsersStatus() {
        System.out.println("\n=== Users Status ===");
        List<User> users = userManager.getAllUsers();
        
        for (User user : users) {
            String status = "Active";
            if (user.getWarnings() >= 3) {
                status = "Fined";
            }
            if (user.getFines() >= 3) {
                status = "Banned";
            }
            
            System.out.println("ID: " + user.getUsername() + ", Status: " + status);
            
            // Show pending requests
            List<BorrowRequest> borrowRequests = userManager.getPendingBorrowRequests(user);
            List<PurchaseRequest> purchaseRequests = userManager.getPendingPurchaseRequests(user);
            List<ReturnRequest> returnRequests = userManager.getPendingReturnRequests(user);
            
            if (!borrowRequests.isEmpty() || !purchaseRequests.isEmpty() || !returnRequests.isEmpty()) {
                System.out.println("  Pending requests:");
                for (BorrowRequest req : borrowRequests) {
                    System.out.println("    - Borrow: " + req.getBook().getTitle());
                }
                for (PurchaseRequest req : purchaseRequests) {
                    System.out.println("    - Purchase: " + req.getBook().getTitle());
                }
                for (ReturnRequest req : returnRequests) {
                    System.out.println("    - Return: " + req.getBook().getTitle());
                }
            }
        }
    }
    
    // Librarian menu methods
    private static void changeLibraryName() {
        System.out.print("Enter new library name: ");
        String newName = scanner.nextLine();
        
        // This would typically update a system configuration
        System.out.println("Library name changed to: " + newName);
        activityLogger.logActivity(currentUser, "Library name change", "Changed to: " + newName);
    }
    
    private static void manageCategories() {
        while (true) {
            System.out.println("\n=== Category Management ===");
            System.out.println("1. View all categories");
            System.out.println("2. Add category");
            System.out.println("3. Edit category");
            System.out.println("4. Remove category");
            System.out.println("5. Back to librarian menu");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    viewAllCategories();
                    break;
                case 2:
                    addCategory();
                    break;
                case 3:
                    editCategory();
                    break;
                case 4:
                    removeCategory();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void viewAllCategories() {
        System.out.println("\n=== All Categories ===");
        List<String> categories = bookManager.getCategories();
        
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
    }
    
    private static void addCategory() {
        System.out.print("Enter new category name: ");
        String categoryName = scanner.nextLine();
        
        bookManager.addCategory(categoryName);
        System.out.println("Category added successfully.");
        activityLogger.logActivity(currentUser, "Category added", "Added: " + categoryName);
    }
    
    private static void editCategory() {
        System.out.println("Available categories:");
        List<String> categories = bookManager.getCategories();
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
        
        System.out.print("Select category to edit: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (choice > 0 && choice <= categories.size()) {
            String oldName = categories.get(choice - 1);
            System.out.print("Enter new category name: ");
            String newName = scanner.nextLine();
            
            bookManager.editCategory(oldName, newName);
            System.out.println("Category updated successfully.");
            activityLogger.logActivity(currentUser, "Category edited", 
                                    "Changed " + oldName + " to " + newName);
        }
    }
    
    private static void removeCategory() {
        System.out.println("Available categories:");
        List<String> categories = bookManager.getCategories();
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
        
        System.out.print("Select category to remove: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (choice > 0 && choice <= categories.size()) {
            String categoryName = categories.get(choice - 1);
            
            System.out.print("Are you sure you want to remove " + categoryName + "? (y/n): ");
            String confirm = scanner.nextLine();
            
            if (confirm.toLowerCase().equals("y")) {
                bookManager.removeCategory(categoryName);
                System.out.println("Category removed successfully.");
                activityLogger.logActivity(currentUser, "Category removed", "Removed: " + categoryName);
            }
        }
    }
    
    private static void manageBooks() {
        while (true) {
            System.out.println("\n=== Book Management ===");
            System.out.println("1. View all books");
            System.out.println("2. Add book");
            System.out.println("3. Edit book");
            System.out.println("4. Remove book");
            System.out.println("5. Back to librarian menu");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    viewAllBooks();
                    break;
                case 2:
                    addBook();
                    break;
                case 3:
                    editBook();
                    break;
                case 4:
                    removeBook();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void viewAllBooks() {
        System.out.println("\n=== All Books ===");
        List<Book> books = bookManager.getAllBooks();
        
        for (Book book : books) {
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Category: " + book.getCategory());
            System.out.println("Price: $" + book.getPrice());
            System.out.println("Available copies: " + book.getAvailableCopies());
            System.out.println("---");
        }
    }
    
    private static void addBook() {
        System.out.println("Available categories:");
        List<String> categories = bookManager.getCategories();
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
        
        System.out.print("Select category: ");
        int categoryChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (categoryChoice <= 0 || categoryChoice > categories.size()) {
            System.out.println("Invalid category selection.");
            return;
        }
        
        String category = categories.get(categoryChoice - 1);
        
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        
        System.out.print("Enter price: $");
        double price = scanner.nextDouble();
        
        System.out.print("Enter number of copies: ");
        int copies = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        Book newBook = new Book(title, author, category, price, copies);
        bookManager.addBook(newBook);
        
        System.out.println("Book added successfully.");
        activityLogger.logActivity(currentUser, "Book added", "Added: " + title);
    }
    
    private static void editBook() {
        System.out.print("Enter book title to edit: ");
        String title = scanner.nextLine();
        
        Book book = bookManager.findBookByTitle(title);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        
        System.out.println("Current book details:");
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Category: " + book.getCategory());
        System.out.println("Price: $" + book.getPrice());
        System.out.println("Available copies: " + book.getAvailableCopies());
        
        System.out.println("\nEnter new details (press Enter to keep current):");
        
        System.out.print("New title: ");
        String newTitle = scanner.nextLine();
        if (!newTitle.isEmpty()) book.setTitle(newTitle);
        
        System.out.print("New author: ");
        String newAuthor = scanner.nextLine();
        if (!newAuthor.isEmpty()) book.setAuthor(newAuthor);
        
        System.out.print("New price: $");
        String newPriceStr = scanner.nextLine();
        if (!newPriceStr.isEmpty()) {
            try {
                double newPrice = Double.parseDouble(newPriceStr);
                book.setPrice(newPrice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format.");
            }
        }
        
        System.out.print("New copies: ");
        String newCopiesStr = scanner.nextLine();
        if (!newCopiesStr.isEmpty()) {
            try {
                int newCopies = Integer.parseInt(newCopiesStr);
                book.setAvailableCopies(newCopies);
            } catch (NumberFormatException e) {
                System.out.println("Invalid copies format.");
            }
        }
        
        System.out.println("Book updated successfully.");
        activityLogger.logActivity(currentUser, "Book edited", "Edited: " + book.getTitle());
    }
    
    private static void removeBook() {
        System.out.print("Enter book title to remove: ");
        String title = scanner.nextLine();
        
        Book book = bookManager.findBookByTitle(title);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        
        System.out.print("Are you sure you want to remove " + title + "? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.toLowerCase().equals("y")) {
            bookManager.removeBook(title);
            System.out.println("Book removed successfully.");
            activityLogger.logActivity(currentUser, "Book removed", "Removed: " + title);
        }
    }
    
    private static void updateBookPrices() {
        System.out.println("\n=== Update Book Prices ===");
        List<Book> books = bookManager.getAllBooks();
        
        for (Book book : books) {
            System.out.println("Title: " + book.getTitle() + ", Current price: $" + book.getPrice());
            System.out.print("New price (or press Enter to keep current): $");
            String newPriceStr = scanner.nextLine();
            
            if (!newPriceStr.isEmpty()) {
                try {
                    double newPrice = Double.parseDouble(newPriceStr);
                    book.setPrice(newPrice);
                    System.out.println("Price updated to $" + newPrice);
                    activityLogger.logActivity(currentUser, "Price updated", 
                                            "Updated " + book.getTitle() + " to $" + newPrice);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price format. Keeping current price.");
                }
            }
        }
    }
    
    private static void viewBorrowedPurchasedBooks() {
        while (true) {
            System.out.println("\n=== Borrowed/Purchased Books ===");
            System.out.println("1. View purchased books");
            System.out.println("2. View borrowed books");
            System.out.println("3. View returned books");
            System.out.println("4. Back to librarian menu");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    viewPurchasedBooks();
                    break;
                case 2:
                    viewBorrowedBooks();
                    break;
                case 3:
                    viewReturnedBooks();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void viewPurchasedBooks() {
        System.out.println("\n=== Purchase Requests ===");
        List<PurchaseRequest> requests = userManager.getAllPurchaseRequests();
        
        if (requests.isEmpty()) {
            System.out.println("No purchase requests found.");
            return;
        }
        
        for (PurchaseRequest request : requests) {
            System.out.println("User: " + request.getUser().getUsername());
            System.out.println("Book: " + request.getBook().getTitle());
            System.out.println("Status: " + request.getStatus());
            System.out.println("---");
        }
        
        System.out.print("Enter username to approve/decline (or press Enter to skip): ");
        String username = scanner.nextLine();
        
        if (!username.isEmpty()) {
            approveDeclinePurchase(username);
        }
    }
    
    private static void viewBorrowedBooks() {
        System.out.println("\n=== Borrow Requests ===");
        List<BorrowRequest> requests = userManager.getAllBorrowRequests();
        
        if (requests.isEmpty()) {
            System.out.println("No borrow requests found.");
            return;
        }
        
        for (BorrowRequest request : requests) {
            System.out.println("User: " + request.getUser().getUsername());
            System.out.println("Book: " + request.getBook().getTitle());
            System.out.println("Duration: " + request.getDurationDays() + " days");
            System.out.println("Status: " + request.getStatus());
            System.out.println("---");
        }
        
        System.out.print("Enter username to approve/decline (or press Enter to skip): ");
        String username = scanner.nextLine();
        
        if (!username.isEmpty()) {
            approveDeclineBorrow(username);
        }
    }
    
    private static void viewReturnedBooks() {
        System.out.println("\n=== Return Requests ===");
        List<ReturnRequest> requests = userManager.getAllReturnRequests();
        
        if (requests.isEmpty()) {
            System.out.println("No return requests found.");
            return;
        }
        
        for (ReturnRequest request : requests) {
            System.out.println("User: " + request.getUser().getUsername());
            System.out.println("Book: " + request.getBook().getTitle());
            System.out.println("Status: " + request.getStatus());
            System.out.println("---");
        }
        
        System.out.print("Enter username to process return (or press Enter to skip): ");
        String username = scanner.nextLine();
        
        if (!username.isEmpty()) {
            processReturn(username);
        }
    }
    
    private static void approveDeclinePurchase(String username) {
        System.out.print("Approve (a) or decline (d) purchase for " + username + "? ");
        String choice = scanner.nextLine().toLowerCase();
        
        if (choice.equals("a")) {
            userManager.approvePurchase(username);
            System.out.println("Purchase approved.");
            activityLogger.logActivity(currentUser, "Purchase approved", "Approved for: " + username);
        } else if (choice.equals("d")) {
            userManager.declinePurchase(username);
            System.out.println("Purchase declined.");
            activityLogger.logActivity(currentUser, "Purchase declined", "Declined for: " + username);
        }
    }
    
    private static void approveDeclineBorrow(String username) {
        System.out.print("Approve (a) or decline (d) borrow for " + username + "? ");
        String choice = scanner.nextLine().toLowerCase();
        
        if (choice.equals("a")) {
            userManager.approveBorrow(username);
            System.out.println("Borrow approved.");
            activityLogger.logActivity(currentUser, "Borrow approved", "Approved for: " + username);
        } else if (choice.equals("d")) {
            userManager.declineBorrow(username);
            System.out.println("Borrow declined.");
            activityLogger.logActivity(currentUser, "Borrow declined", "Declined for: " + username);
        }
    }
    
    private static void processReturn(String username) {
        ReturnRequest request = userManager.findReturnRequest(username);
        if (request == null) {
            System.out.println("Return request not found.");
            return;
        }
        
        // Check if overdue
        BorrowRequest borrowRequest = userManager.findBorrowRequest(username, request.getBook().getTitle());
        if (borrowRequest != null && borrowRequest.isOverdue()) {
            System.out.println("Book is overdue! Applying warning.");
            User user = userManager.findUser(username);
            userManager.addWarning(user);
            
            if (user.getWarnings() >= 3) {
                System.out.println("User has 3 warnings. Applying fine.");
                userManager.addFine(user, 25.0); // Default fine amount
                
                if (user.getFines() >= 3) {
                    System.out.println("User has 3 fines. Banning user.");
                    userManager.banUser(username);
                }
            }
        }
        
        userManager.processReturn(username);
        System.out.println("Return processed successfully.");
        activityLogger.logActivity(currentUser, "Return processed", "Processed return for: " + username);
    }
    
    private static void logout() {
        if (currentUser != null) {
            activityLogger.logActivity(currentUser, "Logout", "User logged out");
            currentUser = null;
        }
        System.out.println("Logged out successfully.");
    }
}
