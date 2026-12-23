# Cipher Cracker

A Java program that cracks secret messages without knowing the key.
It works on two classic ciphers, Caesar and Vigenère, and finds out by itself which one was used.

## How it works

1. **Detect the cipher.** The program calculates the *Index of Coincidence*, which measures how often letters repeat.
   Normal English is around 0.066. Caesar keeps that number the same, and Vigenère makes it lower.
2. **Try the keys.**
   - Caesar: all 26 shifts.
   - Vigenère: every word with 4 letters or more from a list of 10,000 English words, in parallel.
3. **Score every result.** The more English words appear in the text, the higher the score. Long words are worth more. The highest score wins.

## Example

```text
Encrypted: YOGI BA C HTVV WMOMN CWPGD JTAGD ZQXPKM WTIPCHPL IZQGCPAXQGO ...
Detected Type: Vigenere
Best Key Found: POLITICAL
Result:    JAVA IS A HIGH LEVEL CLASS BASED OBJECT ORIENTED PROGRAMMING LANGUAGE ...
```

## How to run

You need Java (JDK) 8 or newer.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp "out;resources" Main
```

On Mac or Linux, write `out:resources` instead of `out;resources`.

To crack a different message, change `testText` in `src/Main.java`.

## What is not perfect yet

- A Vigenère key is found only if it is a word in `resources/words.txt`.
- Short messages are hard, because there are not enough letters to detect the cipher.
- It only works on English text.
