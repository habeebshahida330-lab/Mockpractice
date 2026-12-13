import java.util.Scanner;

public class ValidatePassword {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine();
        boolean uppercase = false;
        boolean lowercase = false;
        boolean digit = false;
        boolean special = false;
        boolean whitespace = false;

        for (char character : password.toCharArray()) {
            if (Character.isUpperCase(character)) {
                uppercase = true;
            } else if (Character.isLowerCase(character)) {
                lowercase = true;
            } else if (Character.isDigit(character)) {
                digit = true;
            } else if (Character.isWhitespace(character)) {
                whitespace = true;
            } else {
                special = true;
            }
        }

        boolean valid = password.length() >= 8 && uppercase && lowercase && digit && special && !whitespace;
        System.out.println(valid ? "Valid Password" : "Invalid Password");
    }
}
