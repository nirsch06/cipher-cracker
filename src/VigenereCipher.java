import java.util.Comparator;
import java.util.Optional;

public class VigenereCipher extends Cipher {

    @Override
    public String encrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        key = key.toUpperCase();
        int keyIndex = 0;
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                int p = Convertor_numText.charToNum(c);
                int k = Convertor_numText.charToNum(key.charAt(keyIndex % key.length()));
                result.append(Convertor_numText.numToChar(p + k));
                keyIndex++;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    public String decrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        key = key.toUpperCase();
        int keyIndex = 0;
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                int cNum = Convertor_numText.charToNum(c);
                int kNum = Convertor_numText.charToNum(key.charAt(keyIndex % key.length()));
                result.append(Convertor_numText.numToChar(cNum - kNum));
                keyIndex++;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    public String crack(String encryptedText, ScoringEngine scorer) {
        System.out.println("Vigenere engine starting (High Precision Mode)...");


        String bestKey = scorer.getDictionary().parallelStream()
                .filter(key -> key.length() >= 4) // מפתח חייב להיות לפחות 4 אותיות לדיוק
                .max(Comparator.comparingDouble(key -> scorer.getScore(decrypt(encryptedText, key))))
                .orElse("");

        if (bestKey.isEmpty()) return "Could not crack the message.";

        String finalResult = decrypt(encryptedText, bestKey);
        double finalScore = scorer.getScore(finalResult);

        System.out.println("Cracking complete.");
        System.out.println("Best Key Found: " + bestKey);
        System.out.println("Confidence Score: " + finalScore);

        return finalResult;
    }
    @Override
    public String getName() { return "Vigenere"; }
}