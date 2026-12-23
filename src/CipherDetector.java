public class CipherDetector {

    public static String detect(String text) {
        double ic = calculateIC(text.replaceAll("[^a-zA-Z]", "").toUpperCase());
        System.out.println("Detected Index of Coincidence: " + ic);

        // באנגלית: IC של ~0.066 מעיד על הצפנה פשוטה (קיסר)
        // IC של ~0.038-0.045 מעיד על הצפנה מורכבת (ויז'נר)
        if (ic > 0.055) {
            return "Caesar";
        } else {
            return "Vigenere";
        }
    }

    private static double calculateIC(String text) {
        int n = text.length();
        if (n <= 1) return 0;

        int[] frequencies = new int[26];
        for (char c : text.toCharArray()) {
            frequencies[c - 'A']++;
        }

        double sum = 0;
        for (int f : frequencies) {
            sum += f * (f - 1);
        }

        return sum / (n * (n - 1));
    }
}