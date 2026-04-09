package org.owasp.webgoat.plugin.challenge7;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * SHA-256 hash generator.
 * This class replaces the previous MD5 implementation with SHA-256 for improved security.
 * <p>
 * This class takes as input a message of arbitrary length and produces
 * as output a 256-bit "fingerprint" or "message digest" of the input.
 * SHA-256 is intended for digital signature applications, where a
 * large file must be "compressed" in a secure manner before being
 * encrypted with a private (secret) key under a public-key cryptosystem
 * such as RSA.
 * <p>
 * For more information see FIPS PUB 180-4.
 *
 * @author Santeri Paavolainen http://santtu.iki.fi/md5/
 * @author Stephen Ostermiller http://ostermiller.org/contact.pl?regarding=Java+Utilities
 * @since ostermillerutils 1.00.00
 */
// Replace with SHA-256 or other secure hash implementation using java.security.MessageDigest

public class MD5 {

    private MessageDigest digest;

    /**
     * Class constructor
     *
     * @since ostermillerutils 1.00.00
     */
    public MD5() {
        reset();
    }

    /**
     * Command line program that will take files as arguments
     * and output the SHA-256 sum for each file.
     *
     * @param args command line arguments
     * @since ostermillerutils 1.00.00
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Please specify a file.");
        } else {
            for (String element : args) {
                try {
                    System.out.println(MD5.getHashString(new File(element)) + " " + element);
                } catch (IOException x) {
                    System.err.println(x.getMessage());
                }
            }
        }
    }

    /**
     * Gets this hash sum as an array of 32 bytes.
     *
     * @return Array of 32 bytes, the hash of all updated bytes.
     * @since ostermillerutils 1.00.00
     */
    public byte[] getHash() {
        return digest.digest();
    }

    /**
     * Returns 64-character hex representation of this hash.
     *
     * @return String representation of this object's hash.
     * @since ostermillerutils 1.00.00
     */
    public String getHashString() {
        return toHex(this.getHash());
    }

    /**
     * Gets the SHA-256 hash of the given byte array.
     *
     * @param b byte array for which a SHA-256 hash is desired.
     * @return Array of 32 bytes, the hash of all updated bytes.
     * @since ostermillerutils 1.00.00
     */
    public static byte[] getHash(byte[] b) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return digest.digest(b);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not supported", e);
        }
    }

    /**
     * Gets the SHA-256 hash of the given byte array.
     *
     * @param b byte array for which a SHA-256 hash is desired.
     * @return 64-character hex representation the data's SHA-256 hash.
     * @since ostermillerutils 1.00.00
     */
    public static String getHashString(byte[] b) {
        return toHex(getHash(b));
    }

    /**
     * Gets the SHA-256 hash the data on the given InputStream.
     *
     * @param in InputStream for which a SHA-256 hash is desired.
     * @return Array of 32 bytes, the hash of all updated bytes.
     * @throws IOException if an I/O error occurs.
     * @since ostermillerutils 1.00.00
     */
    public static byte[] getHash(InputStream in) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] buffer = new byte[1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                digest.update(buffer, 0, read);
            }
            return digest.digest();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not supported", e);
        }
    }

    /**
     * Gets the SHA-256 hash the data on the given InputStream.
     *
     * @param in InputStream for which a SHA-256 hash is desired.
     * @return 64-character hex representation the data's SHA-256 hash.
     * @throws IOException if an I/O error occurs.
     * @since ostermillerutils 1.00.00
     */
    public static String getHashString(InputStream in) throws IOException {
        return toHex(getHash(in));
    }

    /**
     * Gets the SHA-256 hash of the given file.
     *
     * @param f file for which a SHA-256 hash is desired.
     * @return Array of 32 bytes, the hash of all updated bytes.
     * @throws IOException if an I/O error occurs.
     * @since ostermillerutils 1.00.00
     */
    public static byte[] getHash(File f) throws IOException {
        try (InputStream is = new FileInputStream(f)) {
            return getHash(is);
        }
    }

    /**
     * Gets the SHA-256 hash of the given file.
     *
     * @param f file for which a SHA-256 hash is desired.
     * @return 64-character hex representation the data's SHA-256 hash.
     * @throws IOException if an I/O error occurs.
     * @since ostermillerutils 1.00.00
     */
    public static String getHashString(File f) throws IOException {
        try (InputStream is = new FileInputStream(f)) {
            return getHashString(is);
        }
    }

    /**
     * Gets the SHA-256 hash of the given String.
     * The string is converted to bytes using the current
     * platform's default character encoding.
     *
     * @param s String for which a SHA-256 hash is desired.
     * @return Array of 32 bytes, the hash of all updated bytes.
     * @since ostermillerutils 1.00.00
     */
    public static byte[] getHash(String s) {
        return getHash(s.getBytes());
    }

    /**
     * Gets the SHA-256 hash of the given String.
     * The string is converted to bytes using the current
     * platform's default character encoding.
     *
     * @param s String for which a SHA-256 hash is desired.
     * @return 64-character hex representation the data's SHA-256 hash.
     * @since ostermillerutils 1.00.00
     */
    public static String getHashString(String s) {
        return getHashString(s.getBytes());
    }

    /**
     * Gets the SHA-256 hash of the given String.
     *
     * @param s   String for which a SHA-256 hash is desired.
     * @param enc The name of a supported character encoding.
     * @return Array of 32 bytes, the hash of all updated bytes.
     * @throws UnsupportedEncodingException If the named encoding is not supported.
     * @since ostermillerutils 1.00.00
     */
    public static byte[] getHash(String s, String enc) throws UnsupportedEncodingException {
        return getHash(s.getBytes(enc));
    }

    /**
     * Gets the SHA-256 hash of the given String.
     *
     * @param s   String for which a SHA-256 hash is desired.
     * @param enc The name of a supported character encoding.
     * @return 64-character hex representation the data's SHA-256 hash.
     * @throws UnsupportedEncodingException If the named encoding is not supported.
     * @since ostermillerutils 1.00.00
     */
    public static String getHashString(String s, String enc) throws UnsupportedEncodingException {
        return getHashString(s.getBytes(enc));
    }

    /**
     * Reset the SHA-256 sum to its initial state.
     *
     * @since ostermillerutils 1.00.00
     */
    public void reset() {
        try {
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not supported", e);
        }
    }

    /**
     * Returns 64-character hex representation of this hash.
     *
     * @return String representation of this object's hash.
     * @since ostermillerutils 1.00.00
     */
    @Override
    public String toString() {
        return getHashString();
    }

    /**
     * Update this hash with the given data.
     *
     * @param buffer Array of bytes to be hashed.
     * @param offset Offset to buffer array.
     * @param length number of bytes to hash.
     * @since ostermillerutils 1.00.00
     */
    public void update(byte buffer[], int offset, int length) {
        digest.update(buffer, offset, length);
    }

    /**
     * Update this hash with the given data.
     *
     * @param buffer Array of bytes to be hashed.
     * @param length number of bytes to hash.
     * @since ostermillerutils 1.00.00
     */
    public void update(byte buffer[], int length) {
        update(buffer, 0, length);
    }

    /**
     * Update this hash with the given data.
     *
     * @param buffer Array of bytes to be hashed.
     * @since ostermillerutils 1.00.00
     */
    public void update(byte buffer[]) {
        update(buffer, 0, buffer.length);
    }

    /**
     * Updates this hash with a single byte.
     *
     * @param b byte to be hashed.
     * @since ostermillerutils 1.00.00
     */
    public void update(byte b) {
        digest.update(b);
    }

    /**
     * Update this hash with a String.
     * The string is converted to bytes using the current
     * platform's default character encoding.
     *
     * @param s String to be hashed.
     * @since ostermillerutils 1.00.00
     */
    public void update(String s) {
        update(s.getBytes());
    }

    /**
     * Update this hash with a String.
     *
     * @param s   String to be hashed.
     * @param enc The name of a supported character encoding.
     * @throws UnsupportedEncodingException If the named encoding is not supported.
     * @since ostermillerutils 1.00.00
     */
    public void update(String s, String enc) throws UnsupportedEncodingException {
        update(s.getBytes(enc));
    }

    /**
     * Turns array of bytes into string representing each byte as
     * a two digit unsigned hex number.
     *
     * @param hash Array of bytes to convert to hex-string
     * @return Generated hex string
     * @since ostermillerutils 1.00.00
     */
    private static String toHex(byte hash[]) {
        StringBuilder buf = new StringBuilder(hash.length * 2);
        for (byte element : hash) {
            int intVal = element & 0xff;
            if (intVal < 0x10) {
                // append a zero before a one digit hex
                // number to make it two digits.
                buf.append("0");
            }
            buf.append(Integer.toHexString(intVal));
        }
        return buf.toString();
    }
}