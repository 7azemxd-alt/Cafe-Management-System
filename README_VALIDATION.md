# Input Validation System for Library Management

This document describes the comprehensive input validation system implemented in the Library Management System.

## Features

### 🌍 Multi-Language Support
- **English**: Standard English input validation
- **Arabic**: Support for Arabic characters in usernames and names
- **Bilingual Interface**: All prompts and error messages in both languages

### ✅ Input Validation Rules

#### Email Validation
- **Format**: Must follow standard email format (user@domain.com)
- **Examples**:
  - ✅ `john.doe@email.com`
  - ✅ `user123@domain.org`
  - ❌ `34438` (invalid)
  - ❌ `invalid-email` (no @ symbol)
  - ❌ `@domain.com` (no username)

#### Username Validation
- **Length**: 3-20 characters
- **English Mode**: Letters, numbers, and underscores only
- **Arabic Mode**: Arabic characters, letters, numbers, and underscores
- **Examples**:
  - ✅ `john_doe`, `user123`, `admin`
  - ✅ `محمد_123`, `أحمد_علي` (Arabic mode)
  - ❌ `ab` (too short)
  - ❌ `very_long_username_that_exceeds_limit` (too long)
  - ❌ `user@name` (invalid characters)

#### Password Validation
- **Length**: Minimum 8 characters
- **Requirements**:
  - At least one lowercase letter
  - At least one uppercase letter
  - At least one number
  - Only letters, numbers, and @$!%*?&
- **Examples**:
  - ✅ `Password123`, `SecurePass456`
  - ❌ `password` (no uppercase, no number)
  - ❌ `PASSWORD123` (no lowercase)
  - ❌ `Pass123` (too short)

#### Name Validation
- **Length**: 2-50 characters
- **English Mode**: Letters and spaces only
- **Arabic Mode**: Arabic characters, letters, and spaces
- **Examples**:
  - ✅ `John Doe`, `Sara Wilson`
  - ✅ `محمد أحمد`, `أحمد علي` (Arabic mode)
  - ❌ `J` (too short)
  - ❌ `123` (numbers not allowed)

#### Phone Validation
- **Length**: 7-15 digits
- **Formats**: Supports various phone formats
- **Examples**:
  - ✅ `+1234567890`, `123-456-7890`
  - ✅ `(123) 456-7890`, `123 456 7890`
  - ❌ `123` (too short)
  - ❌ `abc-def-ghij` (letters not allowed)

## Usage

### Basic Validation
```java
// Check if email is valid
boolean isValid = InputValidator.isValidEmail("user@example.com");

// Check if username is valid (with Arabic support)
boolean isValid = InputValidator.isValidUsername("محمد_123", true);
```

### Interactive Input with Validation
```java
// Get valid email from user
String email = InputValidator.getValidEmail("Enter email: ");

// Get valid username with Arabic support
String username = InputValidator.getValidUsername("Enter username: ", true);

// Get valid password
String password = InputValidator.getValidPassword("Enter password: ");

// Get valid choice between 1-5
int choice = InputValidator.getValidChoice("Enter choice (1-5): ", 1, 5);
```

### Language Selection
```java
// Show language selection menu
System.out.println("Select your preferred language / اختر لغتك المفضلة:");
System.out.println("1. English");
System.out.println("2. العربية (Arabic)");

int languageChoice = InputValidator.getValidChoice("Enter choice / أدخل الاختيار (1-2): ", 1, 2);
boolean allowArabic = (languageChoice == 2);

String languagePrefix = allowArabic ? "🇸🇦 " : "🇺🇸 ";

// Use language-specific prompts
String username = InputValidator.getValidUsername(
    languagePrefix + "Enter username / أدخل اسم المستخدم: ", allowArabic);
```

## Error Messages

The system provides clear, bilingual error messages:

```
❌ Invalid email format! Please use format: user@example.com
   Examples: john.doe@email.com, user123@domain.org

❌ Invalid username! Must be 3-20 characters, letters, numbers, or Arabic characters only
   Examples: john_doe, user123, محمد_123

❌ Password must be at least 8 characters long and contain:
   - At least one lowercase letter
   - At least one uppercase letter
   - At least one number
   - Only letters, numbers, and @$!%*?&
```

## Testing

Run the validation demo to see examples:

```bash
javac *.java
java ValidationDemo
```

This will show:
- Valid and invalid email examples
- Username validation with Arabic support
- Password strength requirements
- Phone number format validation

## Integration with Library System

The validation system is fully integrated into:

1. **User Registration**: Validates all user input fields
2. **User Login**: Ensures proper username/password format
3. **Book Management**: Validates book titles, prices, and quantities
4. **Menu Navigation**: Ensures valid menu choices

## Benefits

- **Data Integrity**: Prevents invalid data from entering the system
- **User Experience**: Clear feedback on what's wrong and how to fix it
- **Multilingual**: Supports both English and Arabic users
- **Security**: Strong password requirements
- **Consistency**: Uniform validation across all input fields

## Future Enhancements

- Support for additional languages
- Customizable validation rules
- Real-time validation feedback
- Integration with external validation services
