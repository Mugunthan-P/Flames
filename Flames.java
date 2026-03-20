import java.util.Scanner;

public class Flames {
    public static String calculateFlames(String name1, String name2) {
        // Remove spaces and make lowercase
        String s1 = name1.replaceAll("\\s+", "").toLowerCase();
        String s2 = name2.replaceAll("\\s+", "").toLowerCase();

        int[] freq = new int[26];
        for (char c : s1.toCharArray()) {
            if (Character.isLetter(c)) {
                freq[c - 'a']++;
            }
        }
        for (char c : s2.toCharArray()) {
            if (Character.isLetter(c)) {
                freq[c - 'a']--;
            }
        }

        int unmatched = 0;
        for (int i : freq) {
            unmatched += Math.abs(i);
        }

        String flames = "FLAMES";
        String[] resultMap = {"Friends", "Lovers", "Affectionate", "Marriage", "Enemies", "Siblings"};

        int idx = 0;
        while (flames.length() > 1) {
            idx = (idx + unmatched - 1) % flames.length();
            flames = flames.substring(0, idx) + flames.substring(idx + 1);
        }

        int finalIndex = "FLAMES".indexOf(flames.charAt(0));
        return resultMap[finalIndex];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== FLAMES Relationship Calculator ===");
        System.out.print("Enter first name: ");
        String name1 = scanner.nextLine();
        System.out.print("Enter second name: ");
        String name2 = scanner.nextLine();
        String relation = calculateFlames(name1, name2);
        System.out.println("Result: " + relation);
        scanner.close();
    }
}
