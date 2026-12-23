public class Main {
        public static void main(String[] args) {
            // 1. אתחול תשתיות
            ScoringEngine scorer = new ScoringEngine();
            CaesarCipher caesar = new CaesarCipher();
            VigenereCipher vigenere = new VigenereCipher();

            String testText = "JAVA IS A HIGH LEVEL CLASS BASED OBJECT ORIENTED PROGRAMMING LANGUAGE " +
                    "THAT IS DESIGNED TO HAVE AS FEW IMPLEMENTATION DEPENDENCIES AS POSSIBLE";

            System.out.println("=== STARTING MULTI-CIPHER TEST ===\n");

            // --- בדיקה 1: Caesar Cipher ---
            System.out.println("[TEST 1: CAESAR]");
            String caesarEncrypted = caesar.encrypt(testText, "14"); // הזזה של 14
            runAutoCrack(caesarEncrypted, scorer);

            System.out.println("\n------------------------------------\n");

            // --- בדיקה 2: Vigenere Cipher ---
            System.out.println("[TEST 2: VIGENERE]");
            String vigenereEncrypted = vigenere.encrypt(testText, "political"); // מפתח NETWORK
            System.out.println(vigenereEncrypted);
            runAutoCrack(vigenereEncrypted, scorer);
        }

        /**
         * פונקציית עזר שמזהה ומפצחת אוטומטית
         */
        public static void runAutoCrack(String encrypted, ScoringEngine scorer) {
            // זיהוי סוג
            String type = CipherDetector.detect(encrypted);
            System.out.println("Detected Type: " + type);

            Cipher cipherEngine;
            if (type.equals("Caesar")) {
                cipherEngine = new CaesarCipher();
            } else {
                cipherEngine = new VigenereCipher();
            }

            // פיצוח
            long start = System.currentTimeMillis();
            String result = cipherEngine.crack(encrypted, scorer);
            long end = System.currentTimeMillis();

            System.out.println("Result: " + result);
            System.out.println("Time: " + (end - start) + "ms");
        }
    }