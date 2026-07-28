import java.util.Scanner;
import java.util.regex.Pattern;

public class InputValidator {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );
    
    private static final Pattern USERNAME_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9_]{3,20}$"
    );
    
    private static final Pattern ARABIC_USERNAME_PATTERN = Pattern.compile(
        "^[\\u0600-\\u06FF\\u0750-\\u077F\\u08A0-\\u08FF\\uFB50-\\uFDFF\\uFE70-\\uFEFFa-zA-Z0-9_]{3,20}$"
    );
    
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
        "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{8,}$"
    );
    
    private static final Scanner scanner = new Scanner(System.in);
    
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }
    
    public static boolean isValidUsername(String username, boolean allowArabic) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        
        String trimmedUsername = username.trim();
        
        if (allowArabic) {
            return ARABIC_USERNAME_PATTERN.matcher(trimmedUsername).matches();
        } else {
            return USERNAME_PATTERN.matcher(trimmedUsername).matches();
        }
    }
    
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        return PASSWORD_PATTERN.matcher(password).matches();
    }
    
    public static String getValidEmail(String prompt) {
        while (true) {
            System.out.print(prompt);
            String email = scanner.nextLine().trim();
            
            if (isValidEmail(email)) {
                return email;
            } else {
                System.out.println("❌ Invalid email format! Please use format: user@example.com");
                System.out.println("   Examples: john.doe@email.com, user123@domain.org");
            }
        }
    }
    
    public static String getValidUsername(String prompt, boolean allowArabic) {
        while (true) {
            System.out.print(prompt);
            String username = scanner.nextLine().trim();
            
            if (isValidUsername(username, allowArabic)) {
                return username;
            } else {
                if (allowArabic) {
                    System.out.println("❌ Invalid username! Must be 3-20 characters, letters, numbers, or Arabic characters only");
                } else {
                    System.out.println("❌ Invalid username! Must be 3-20 characters, letters and numbers only");
                }
                System.out.println("   Examples: john_doe, user123, محمد_123");
            }
        }
    }
    
    public static String getValidPassword(String prompt) {
        while (true) {
            System.out.print(prompt);
            String password = scanner.nextLine();
            
            if (isValidPassword(password)) {
                return password;
            } else {
                System.out.println("❌ Password must be at least 8 characters long and contain:");
                System.out.println("   - At least one lowercase letter");
                System.out.println("   - At least one uppercase letter");
                System.out.println("   - At least one number");
                System.out.println("   - Only letters, numbers, and @$!%*?&");
            }
        }
    }
    
    public static String getValidName(String prompt, boolean allowArabic) {
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine().trim();
            
            if (name.length() >= 2 && name.length() <= 50) {
                if (allowArabic) {
                    if (name.matches("^[\\u0600-\\u06FF\\u0750-\\u077F\\u08A0-\\u08FF\\uFB50-\\uFDFF\\uFE70-\\uFEFFa-zA-Z\\s]+$")) {
                        return name;
                    }
                } else {
                    if (name.matches("^[a-zA-Z\\s]+$")) {
                        return name;
                    }
                }
            }
            
            if (allowArabic) {
                System.out.println("❌ Invalid name! Must be 2-50 characters, letters and spaces only");
                System.out.println("   Examples: John Doe, محمد أحمد, Sara Wilson");
            } else {
                System.out.println("❌ Invalid name! Must be 2-50 characters, English letters and spaces only");
                System.out.println("   Examples: John Doe, Sara Wilson, Michael Johnson");
            }
        }
    }
    
    public static int getValidChoice(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            try {
                int choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.println("❌ Please enter a number between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number");
            }
        }
    }
    
    public static String getValidPhone(String prompt) {
        while (true) {
            System.out.print(prompt);
            String phone = scanner.nextLine().trim();
            
            // Allow various phone formats
            if (phone.matches("^[+]?[0-9\\s\\-\\(\\)]{7,15}$")) {
                return phone;
            } else {
                System.out.println("❌ Invalid phone number! Must be 7-15 digits");
                System.out.println("   Examples: +1234567890, 123-456-7890, (123) 456-7890");
            }
        }
    }
    
    public static boolean getValidYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("❌ Please enter 'y' or 'n'");
            }
        }
    }
    
    public static String getValidBookTitle(String prompt) {
        while (true) {
            System.out.print(prompt);
            String title = scanner.nextLine().trim();
            
            if (title.length() >= 1 && title.length() <= 200) {
                return title;
            } else {
                System.out.println("❌ Book title must be between 1 and 200 characters");
            }
        }
    }
    
    public static double getValidPrice(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            try {
                double price = Double.parseDouble(input);
                if (price >= 0 && price <= 10000) {
                    return price;
                } else {
                    System.out.println("❌ Price must be between $0 and $10,000");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid price (e.g., 19.99)");
            }
        }
    }
    
    public static int getValidCopies(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            try {
                int copies = Integer.parseInt(input);
                if (copies >= 0 && copies <= 1000) {
                    return copies;
                } else {
                    System.out.println("❌ Number of copies must be between 0 and 1000");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number");
            }
        }
    }
    
    public static int getValidDuration(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            try {
                int duration = Integer.parseInt(input);
                if (duration >= 1 && duration <= 365) {
                    return duration;
                } else {
                    System.out.println("❌ Duration must be between 1 and 365 days");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number of days");
            }
        }
    }
}
