# Library Management System

A comprehensive Java-based library management system that handles users, books, borrowing, purchasing, and administrative functions.

## Features

### User Management
- **User Roles**: Admin, Librarian, and Regular User
- **User Registration**: New users can register accounts
- **Authentication**: Secure login system
- **Warning System**: 3 warnings = 1 fine, 3 fines = ban
- **User Status Tracking**: Monitor user activities and status

### Book Management
- **Book Categories**: Organize books by genre/subject
- **Book Search**: Search by title, author, or category
- **Inventory Management**: Track total and available copies
- **Price Management**: Update book prices
- **ISBN Generation**: Automatic ISBN assignment

### Borrowing System
- **Borrow Requests**: Users request to borrow books
- **Duration Selection**: Choose from 1 week, 2 weeks, 1 month, or 3 months
- **Approval System**: Librarians/Admins must approve requests
- **Due Date Tracking**: Automatic due date calculation
- **Overdue Detection**: Track overdue books and apply penalties

### Purchase System
- **Purchase Requests**: Users request to purchase books
- **Approval Workflow**: Librarians/Admins approve purchases
- **Inventory Updates**: Automatic copy reduction on purchase

### Return System
- **Return Requests**: Users request to return borrowed books
- **Overdue Processing**: Automatic warning/fine application
- **Inventory Restoration**: Return books to available stock

### Administrative Functions
- **User Management**: Change roles, apply fines, ban users
- **Activity Logging**: Comprehensive audit trail
- **Statistics**: User and book statistics
- **Category Management**: Add, edit, remove book categories

## System Architecture

### Core Classes
- **`LibraryManagementSystem`**: Main system controller
- **`User`**: User entity with role, warnings, and fines
- **`Book`**: Book entity with inventory and pricing
- **`UserManager`**: Manages all user-related operations
- **`BookManager`**: Manages all book-related operations
- **`ActivityLogger`**: Tracks all system activities

### Request Classes
- **`BorrowRequest`**: Handles book borrowing requests
- **`PurchaseRequest`**: Handles book purchase requests
- **`ReturnRequest`**: Handles book return requests

### Enums
- **`UserRole`**: Defines user roles (ADMIN, LIBRARIAN, USER)
- **`RequestStatus`**: Defines request statuses (PENDING, APPROVED, DECLINED, etc.)

## How to Use

### 1. Compile the System
```bash
javac *.java
```

### 2. Run the System
```bash
java LibraryManagementSystem
```

### 3. Default Accounts
- **Admin**: username: `admin`, password: `admin123`
- **Librarian**: username: `librarian`, password: `lib123`

### 4. User Workflow

#### Regular User
1. Register a new account
2. Log in
3. Browse books by category
4. Request to borrow or purchase books
5. Wait for approval
6. Return borrowed books
7. View activity history

#### Librarian
1. Log in with librarian account
2. Manage book categories
3. Add/edit/remove books
4. Update book prices
5. Approve/decline user requests
6. Process book returns

#### Admin
1. Log in with admin account
2. View all user activities
3. Manage user roles and permissions
4. Apply fines and warnings
5. Ban problematic users
6. Monitor system statistics

## Key Features

### Warning and Fine System
- **3 Warnings = 1 Fine**: Users get fined after 3 warnings
- **3 Fines = Ban**: Users get banned after 3 fines
- **Automatic Application**: System automatically applies penalties for overdue returns

### Approval Workflow
- All borrowing, purchasing, and return requests require approval
- Only librarians and admins can approve requests
- System maintains audit trail of all approvals

### Search and Filter
- Search books by title, author, or category
- Filter by book category
- View available copies and pricing

### Activity Logging
- Comprehensive logging of all user actions
- Timestamp tracking for all activities
- Role-based activity filtering

## System Requirements

- **Java**: Version 8 or higher
- **Memory**: Minimum 512MB RAM
- **Storage**: Minimal disk space for program files

## File Structure

```
LibraryManagementSystem/
├── LibraryManagementSystem.java  # Main system class
├── User.java                     # User entity class
├── Book.java                     # Book entity class
├── UserManager.java              # User management logic
├── BookManager.java              # Book management logic
├── ActivityLogger.java           # Activity logging system
├── BorrowRequest.java            # Borrow request handling
├── PurchaseRequest.java          # Purchase request handling
├── ReturnRequest.java            # Return request handling
├── Activity.java                 # Activity entity class
├── UserRole.java                 # User role enumeration
├── RequestStatus.java            # Request status enumeration
└── README.md                     # This file
```

## Future Enhancements

- Database integration for persistent storage
- Web-based user interface
- Email notifications for due dates
- Advanced reporting and analytics
- Mobile application support
- Integration with external book databases
- Payment processing for purchases
- Advanced search with filters and sorting

## Security Features

- Password-based authentication
- Role-based access control
- Activity audit logging
- User session management
- Input validation and sanitization

## Support

For questions or issues with the system, please refer to the code comments or create an issue in the project repository.

## License

This project is provided as-is for educational and demonstration purposes.
