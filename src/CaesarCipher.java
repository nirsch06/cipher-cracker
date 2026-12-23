public class CaesarCipher extends Cipher {
    @Override
    public String decrypt(String cipherText, String key) {
        int shift = Integer.parseInt(key);
        int[] nums = Convertor_numText.textToNumbers(cipherText);

        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] - shift;
        }

        return Convertor_numText.numbersToText(nums);
    }

    @Override
    public String encrypt(String text, String key) {
        int shift = Integer.parseInt(key);
        int[] nums = Convertor_numText.textToNumbers(text);

        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] + shift;
        }

        return Convertor_numText.numbersToText(nums);
    }
    @Override
    public String crack(String encryptedText, ScoringEngine scorer) {
        String bestDecryption = "";
        double maxScore = -1.0;
        int bestKey = 0;

        // בקיסר יש רק 26 אפשרויות, לכן Brute Force הוא פתרון מושלם
        for (int i = 0; i < 26; i++) {
            // פענוח זמני עבור המפתח הנוכחי
            String attempt = decrypt(encryptedText, String.valueOf(i));

            // קבלת ניקוד מהמילון/מנוע הסטטיסטי
            double currentScore = scorer.getScore(attempt);

            // אם הציון גבוה יותר ממה שמצאנו עד כה, נשמור את התוצאה
            if (currentScore > maxScore) {
                maxScore = currentScore;
                bestDecryption = attempt;
                bestKey = i;
            }
        }

        System.out.println("Caesar Cracking complete. Best key found: " + bestKey + " (Score: " + maxScore + ")");
        return bestDecryption;
    }
    @Override
    public String getName() { return "Caesar"; }
}