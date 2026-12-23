public class Convertor_numText {
        private static final int ALPHABET_SIZE = 26;

        // --- המרת אות בודדת (כמו קודם) ---
        public static int charToNum(char c) {
            return Character.toUpperCase(c) - 'A';
        }

        public static char numToChar(int n) {
            int positiveN = (n % ALPHABET_SIZE + ALPHABET_SIZE) % ALPHABET_SIZE;
            return (char) (positiveN + 'A');
        }

        // --- המרת טקסט שלם למערך מספרים ---
        public static int[] textToNumbers(String text) {
            String clean = cleanText(text); // ניקוי רווחים וסימנים
            int[] numbers = new int[clean.length()];
            for (int i = 0; i < clean.length(); i++) {
                numbers[i] = charToNum(clean.charAt(i));
            }
            return numbers;
        }

        // --- המרת מערך מספרים חזרה לטקסט ---
        public static String numbersToText(int[] numbers) {
            StringBuilder sb = new StringBuilder();
            for (int n : numbers) {
                sb.append(numToChar(n));
            }
            return sb.toString();
        }

        public static String cleanText(String text) {
            // שומר רק אותיות אנגליות (A-Z)
            return text.replaceAll("[^a-zA-Z]", "").toUpperCase();
        }
    }