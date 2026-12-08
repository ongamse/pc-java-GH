package io.shiftleft.controller;

import java.util.Base64;
import java.util.regex.Pattern;

/**
 * Guards for decoding untrusted Base64 input: bounds the input size and
 * enforces the standard Base64 alphabet before the decoder is invoked.
 */
final class SafeBase64 {

  private static final Pattern STANDARD_ALPHABET = Pattern.compile("^[A-Za-z0-9+/]*={0,2}$");

  private SafeBase64() {
  }

  /**
   * Decodes standard Base64 text after validating its length and alphabet.
   *
   * @param input untrusted Base64 text
   * @param maxEncodedLength maximum accepted length of the encoded text
   * @return decoded bytes
   * @throws IllegalArgumentException if the input is null, too long or not valid Base64
   */
  static byte[] decode(String input, int maxEncodedLength) {
    if (input == null || input.length() > maxEncodedLength || !STANDARD_ALPHABET.matcher(input).matches()) {
      throw new IllegalArgumentException("Invalid base64 input");
    }
    return Base64.getDecoder().decode(input);
  }
}
