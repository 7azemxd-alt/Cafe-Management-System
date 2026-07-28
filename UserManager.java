import java.time.LocalDateTime;
import java.util.*;

public class UserManager {
    private Map<String, User> users;
    private List<BorrowRequest> borrowRequests;
    private List<PurchaseRequest> purchaseRequests;
    private List<ReturnRequest> returnRequests;

    public UserManager() {
        this.users = new HashMap<>();
        this.borrowRequests = new ArrayList<>();
        this.purchaseRequests = new ArrayList<>();
        this.returnRequests = new ArrayList<>();
    }

    public void addUser(User user) {
        users.put(user.getUsername(), user);
    }

    public User findUser(String username) {
        return users.get(username);
    }

    public boolean userExists(String username) {
        return users.containsKey(username);
    }

    public User authenticateUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password) && !user.isBanned()) {
            user.setLastLoginDate(LocalDateTime.now());
            return user;
        }
        return null;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public void changeUserRole(String username, UserRole newRole) {
        User user = users.get(username);
        if (user != null) {
            user.setRole(newRole);
        }
    }

    public void addWarning(User user) {
        user.addWarning();
    }

    public void addFine(User user, double amount) {
        user.addFine(amount);
    }

    public void banUser(String username) {
        User user = users.get(username);
        if (user != null) {
            user.setBanned(true);
        }
    }

    public void removeUser(String username) {
        users.remove(username);
    }

    // Borrow request methods
    public void addBorrowRequest(BorrowRequest request) {
        borrowRequests.add(request);
    }

    public List<BorrowRequest> getAllBorrowRequests() {
        return new ArrayList<>(borrowRequests);
    }

    public List<BorrowRequest> getPendingBorrowRequests(User user) {
        List<BorrowRequest> pending = new ArrayList<>();
        for (BorrowRequest request : borrowRequests) {
            if (request.getUser().getUsername().equals(user.getUsername()) &&
                request.getStatus() == RequestStatus.PENDING) {
                pending.add(request);
            }
        }
        return pending;
    }

    public List<BorrowRequest> getBorrowedBooks(User user) {
        List<BorrowRequest> borrowed = new ArrayList<>();
        for (BorrowRequest request : borrowRequests) {
            if (request.getUser().getUsername().equals(user.getUsername()) &&
                request.getStatus() == RequestStatus.APPROVED) {
                borrowed.add(request);
            }
        }
        return borrowed;
    }

    public void approveBorrow(String username) {
        for (BorrowRequest request : borrowRequests) {
            if (request.getUser().getUsername().equals(username) &&
                request.getStatus() == RequestStatus.PENDING) {
                request.approve(null); // No approver info for now
                break;
            }
        }
    }

    public void declineBorrow(String username) {
        for (BorrowRequest request : borrowRequests) {
            if (request.getUser().getUsername().equals(username) &&
                request.getStatus() == RequestStatus.PENDING) {
                request.setStatus(RequestStatus.DECLINED);
                break;
            }
        }
    }

    // Purchase request methods
    public void addPurchaseRequest(PurchaseRequest request) {
        purchaseRequests.add(request);
    }

    public List<PurchaseRequest> getAllPurchaseRequests() {
        return new ArrayList<>(purchaseRequests);
    }

    public List<PurchaseRequest> getPendingPurchaseRequests(User user) {
        List<PurchaseRequest> pending = new ArrayList<>();
        for (PurchaseRequest request : purchaseRequests) {
            if (request.getUser().getUsername().equals(user.getUsername()) &&
                request.getStatus() == RequestStatus.PENDING) {
                pending.add(request);
            }
        }
        return pending;
    }

    public void approvePurchase(String username) {
        for (PurchaseRequest request : purchaseRequests) {
            if (request.getUser().getUsername().equals(username) &&
                request.getStatus() == RequestStatus.PENDING) {
                request.approve(null); // No approver info for now
                break;
            }
        }
    }

    public void declinePurchase(String username) {
        for (PurchaseRequest request : purchaseRequests) {
            if (request.getUser().getUsername().equals(username) &&
                request.getStatus() == RequestStatus.PENDING) {
                request.setStatus(RequestStatus.DECLINED);
                break;
            }
        }
    }

    // Return request methods
    public void addReturnRequest(ReturnRequest request) {
        returnRequests.add(request);
    }

    public List<ReturnRequest> getAllReturnRequests() {
        return new ArrayList<>(returnRequests);
    }

    public List<ReturnRequest> getPendingReturnRequests(User user) {
        List<ReturnRequest> pending = new ArrayList<>();
        for (ReturnRequest request : returnRequests) {
            if (request.getUser().getUsername().equals(user.getUsername()) &&
                request.getStatus() == RequestStatus.PENDING) {
                pending.add(request);
            }
        }
        return pending;
    }

    public void processReturn(String username) {
        for (ReturnRequest request : returnRequests) {
            if (request.getUser().getUsername().equals(username) &&
                request.getStatus() == RequestStatus.PENDING) {
                request.process(null, false); // No processor info for now
                break;
            }
        }
    }

    public BorrowRequest findBorrowRequest(String username, String bookTitle) {
        for (BorrowRequest request : borrowRequests) {
            if (request.getUser().getUsername().equals(username) &&
                request.getBook().getTitle().equals(bookTitle) &&
                request.getStatus() == RequestStatus.APPROVED) {
                return request;
            }
        }
        return null;
    }

    public ReturnRequest findReturnRequest(String username) {
        for (ReturnRequest request : returnRequests) {
            if (request.getUser().getUsername().equals(username) &&
                request.getStatus() == RequestStatus.PENDING) {
                return request;
            }
        }
        return null;
    }
}
