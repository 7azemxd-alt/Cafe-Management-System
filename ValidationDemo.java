public class ValidationDemo {
    public static void main(String[] args) {
        System.out.println("=== Input Validation System Demo ===\n");
        
        // Test email validation
        System.out.println("📧 Email Validation Examples:");
        testEmailValidation();
        
        System.out.println("\n👤 Username Validation Examples:");
        testUsernameValidation();
        
        System.out.println("\n🔒 Password Validation Examples:");
        testPasswordValidation();
        
        System.out.println("\n📱 Phone Validation Examples:");
        testPhoneValidation();
        
        System.out.println("\n✅ Validation System is ready for use!");
    }
    
    private static void testEmailValidation() {
        String[] validEmails = {
            "user@example.com",
            "john.doe@company.org",
            "test123@domain.co.uk",
            "user+tag@email.com"
        };
        
        String[] invalidEmails = {
            "34438",
            "invalid-email",
            "@domain.com",
            "user@",
            "user.domain.com"
        };
        
        System.out.println("Valid emails:");
        for (String email : validEmails) {
            System.out.println("  ✅ " + email + " -> " + InputValidator.isValidEmail(email));
        }
        
        System.out.println("Invalid emails:");
        for (String email : invalidEmails) {
            System.out.println("  ❌ " + email + " -> " + InputValidator.isValidEmail(email));
        }
    }
    
    private static void testUsernameValidation() {
        String[] validUsernames = {
            "john_doe",
            "user123",
            "admin",
            "محمد_123",
            "أحمد_علي"
        };
        
        String[] invalidUsernames = {
            "ab",           // Too short
            "very_long_username_that_exceeds_limit", // Too long
            "user@name",    // Invalid characters
            "123",          // Only numbers
            "user name"     // Contains space
        };
        
        System.out.println("Valid usernames (English):");
        for (String username : validUsernames) {
            if (username.matches("^[a-zA-Z0-9_]{3,20}$")) {
                System.out.println("  ✅ " + username + " -> " + InputValidator.isValidUsername(username, false));
            }
        }
        
        System.out.println("Valid usernames (Arabic allowed):");
        for (String username : validUsernames) {
            System.out.println("  ✅ " + username + " -> " + InputValidator.isValidUsername(username, true));
        }
        
        System.out.println("Invalid usernames:");
        for (String username : invalidUsernames) {
            System.out.println("  ❌ " + username + " -> " + InputValidator.isValidUsername(username, false));
        }
    }
    
    private static void testPasswordValidation() {
        String[] validPasswords = {
            "Password123",
            "SecurePass456",
            "MyPass789!"
        };
        
        String[] invalidPasswords = {
            "password",     // No uppercase, no number
            "PASSWORD123",  // No lowercase
            "Pass123",      // Too short
            "password123",  // No uppercase
            "Pass",         // Too short, no number
            "Password",     // No number
            "12345678"      // No letters
        };
        
        System.out.println("Valid passwords:");
        for (String password : validPasswords) {
            System.out.println("  ✅ " + password + " -> " + InputValidator.isValidPassword(password));
        }
        
        System.out.println("Invalid passwords:");
        for (String password : invalidPasswords) {
            System.out.println("  ❌ " + password + " -> " + InputValidator.isValidPassword(password));
        }
    }
    
    private static void testPhoneValidation() {
        String[] validPhones = {
            "+1234567890",
            "123-456-7890",
            "(123) 456-7890",
            "123 456 7890",
            "1234567890"
        };
        
        String[] invalidPhones = {
            "123",          // Too short
            "12345678901234567890", // Too long
            "abc-def-ghij", // Contains letters
            "123.456.7890", // Contains dots
            "123@456#7890"  // Contains special chars
        };
        
        System.out.println("Valid phone numbers:");
        for (String phone : validPhones) {
            System.out.println("  ✅ " + phone + " -> " + phone.matches("^[+]?[0-9\\s\\-\\(\\)]{7,15}$"));
        }
        
        System.out.println("Invalid phone numbers:");
        for (String phone : invalidPhones) {
            System.out.println("  ❌ " + phone + " -> " + phone.matches("^[+]?[0-9\\s\\-\\(\\)]{7,15}$"));
        }
    }
}
