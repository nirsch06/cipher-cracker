import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class ScoringEngine {
    private Set<String> dictionary;

    public ScoringEngine() {
        this.dictionary = new HashSet<>();
        loadDictionaryFromResources("words.txt");
    }

    private void loadDictionaryFromResources(String fileName) {
        // שימוש ב-ClassLoader כדי לגשת לקובץ בתוך ה-Resources
        try (InputStream is = getClass().getResourceAsStream("/words.txt")) {
            if (is == null) {
                throw new IllegalArgumentException("File not found in resources: " + fileName);
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String word = line.trim().toUpperCase();
                    if (!word.isEmpty()) {
                        dictionary.add(word);
                    }
                }
                System.out.println("Dictionary loaded successfully from resources. Words: " + dictionary.size());
            }
        } catch (Exception e) {
            System.err.println("Critical error: Could not load internal dictionary!");
            e.printStackTrace();
        }
    }

    public double getScore(String text) {
        double score = 0;
        String upperText = text.toUpperCase();

        for (String word : dictionary) {
            // מילים קצרות מדי (כמו IS, TO, HE) יוצרות "רעש" כי הן מופיעות בטעות
            if (word.length() < 4) continue;

            if (upperText.contains(word)) {
                // ניקוד מעריכי: מילה של 6 אותיות שווה הרבה יותר מ-2 מילים של 3
                score += Math.pow(word.length(), 2);
            }
        }
        return score;
    }
    public Set<String> getDictionary() {
        return dictionary;
    }
}