package practice.Day1;

public class CharacterCount {
    public static void main(String[] args) {

        String input = "programming";
        char target = 'm';
        int count = 0;

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == target) {
                count++;
            }
        }

        System.out.println(count);
    }
}