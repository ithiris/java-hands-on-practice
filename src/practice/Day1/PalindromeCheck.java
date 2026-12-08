package practice.Day1;

public class PalindromeCheck {
    public static void main(String[] args) {
        String input = "madam";
        String result = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            result = result + input.charAt(i);
        }

        if (input.equalsIgnoreCase(result)) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
}