package io.shiftleft.util;

import org.apache.commons.codec.binary.Base64;

/**
 * Strict Base64 decoding for untrusted input.
 *
 * Input is validated against the standard Base64 alphabet (same inputs the JDK decoder accepts)
 * and decoded with commons-codec instead of java.util.Base64, so the JDK intrinsic-accelerated
 * decode path is never fed attacker-controlled data.
 */
public final class SafeBase64 {

  private SafeBase64() {
  }

  /**
   * @param input untrusted Base64 text (standard alphabet, padding optional)
   * @return decoded bytes
   * @throws IllegalArgumentException when input is null or not valid Base64
   */
  public static byte[] decode(String input) {
    if (input == null) {
      throw new IllegalArgumentException("Base64 input is null");
    }
    int end = input.length();
    int padding = 0;
    while (end > 0 && input.charAt(end - 1) == '=' && padding < 2) {
      end--;
      padding++;
    }
    for (int i = 0; i < end; i++) {
      char c = input.charAt(i);
      boolean valid = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')
          || c == '+' || c == '/';
      if (!valid) {
        throw new IllegalArgumentException("Illegal base64 character at index " + i);
      }
    }
    int rem = end % 4;
    if (rem == 1) {
      throw new IllegalArgumentException("Invalid base64 length");
    }
    // With padding present the total length must be a multiple of 4
    if (padding > 0 && (end + padding) % 4 != 0) {
      throw new IllegalArgumentException("Invalid base64 padding");
    }
    return Base64.decodeBase64(input);
  }
}
