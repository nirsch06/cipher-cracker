public abstract class Cipher {
    public abstract String encrypt(String text, String key);
    public abstract String decrypt(String text, String key);
    public abstract String crack(String encryptedText, ScoringEngine scorer);
    public abstract String getName();
}