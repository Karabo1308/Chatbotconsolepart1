/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package loginapp;

import java.util.Scanner;

public class Loginapp {

    // --- FIELDS (data stored for the object) ---
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;

    // --- CONSTRUCTOR (packs the data into the object) ---
    public Loginapp(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // METHOD 1: checkUserName – must have underscore and max 5 chars
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // METHOD 2: checkPasswordComplexity – full check: length>=8, upper, digit, special
    public boolean checkPasswordComplexity() {
        if (password.length() < 8) return false;
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    // METHOD 3: checkCellPhoneNumber – exactly +27 then 9 digits
    public boolean checkCellPhoneNumber() {
        return cellPhoneNumber.matches("^\\+27[0-9]{9}$");
    }

    // METHOD 4: registerUser – returns exact error messages from assignment
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your " +
                   "username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains " +
                   "at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        return "Registration successful.";
    }

    // METHOD 5: loginUser – compares entered username/password with stored ones
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    // METHOD 6: returnLoginStatus – returns welcome message or error
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // --- MAIN METHOD with exception handling and menu ---
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Banner
        System.out.println("#===========================================#");
        System.out.println("#           QUICKCHAT — REGISTER MENU         #");
        System.out.println("#===========================================#");
        System.out.println();

        // Menu choice with try-catch to prevent crash on letters
        int choice = 0;
        boolean valid = false;
        while (!valid) {
            System.out.println("Please select an option:");
            System.out.println("  1) Register");
            System.out.println("  2) Login");
            System.out.print("Enter your choice (1 or 2): ");
            try {
                choice = scanner.nextInt();
                valid = true;
            } catch (Exception e) {
                System.out.println("Oops! Please enter a number (1 or 2).");
                scanner.nextLine(); // clear bad input
            }
        }
        scanner.nextLine(); // clear the Enter key

        if (choice == 1) {
            System.out.println("\n-- Registration --");
            System.out.print("First name: ");
            String first = scanner.nextLine();
            System.out.print("Last name: ");
            String last = scanner.nextLine();
            System.out.print("Username: ");
            String uname = scanner.nextLine();
            System.out.print("Password: ");
            String pass = scanner.nextLine();
            System.out.print("Cell phone number (+27...): ");
            String cell = scanner.nextLine();

            Loginapp user = new Loginapp(first, last, uname, pass, cell);
            String result = user.registerUser();
            System.out.println(result);

            if (result.equals("Registration successful.")) {
                System.out.println("\n--- LOGIN ---");
                System.out.print("Enter your username: ");
                String loginUname = scanner.nextLine();
                System.out.print("Enter your password: ");
                String loginPass = scanner.nextLine();
                System.out.println(user.returnLoginStatus(loginUname, loginPass));
            }
        } else if (choice == 2) {
            System.out.println("Please register first (option 1).");
        } else {
            System.out.println("Invalid option. Please enter 1 or 2.");
        }

        scanner.close();
    }
}

