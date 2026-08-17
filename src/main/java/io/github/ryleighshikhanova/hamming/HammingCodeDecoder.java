package io.github.ryleighshikhanova.hamming;

import java.util.Objects;

/**
 * Evaluates the parity checks of a binary Hamming code word and computes its syndrome.
 *
 * <p>For a code word containing at most one corrupted bit, a non-zero syndrome identifies
 * the one-based position of that bit. Standard Hamming codes cannot reliably diagnose
 * arbitrary multi-bit corruption.</p>
 */
public final class HammingCodeDecoder {

    /**
     * Checks a Hamming code word using the supplied parity convention.
     *
     * @param code binary Hamming code word, with bit positions counted from one at the left
     * @param parity expected parity convention
     * @return the parity-check result
     * @throws NullPointerException if {@code code} or {@code parity} is {@code null}
     * @throws IllegalArgumentException if {@code code} is empty or contains non-binary characters
     */
    public DecodeResult decode(String code, Parity parity) {
        Objects.requireNonNull(code, "code");
        Objects.requireNonNull(parity, "parity");

        if (code.isEmpty()) {
            throw new IllegalArgumentException("Code cannot be empty");
        }
        if (!code.matches("[01]+")) {
            throw new IllegalArgumentException("Code must contain only 0 and 1");
        }

        int syndrome = 0;

        for (int parityBit = 1;
             parityBit > 0 && parityBit <= code.length();
             parityBit <<= 1) {

            int ones = countCoveredOnes(code, parityBit);
            if ((ones & 1) != parity.expectedRemainder()) {
                syndrome |= parityBit;
            }
        }

        return new DecodeResult(syndrome);
    }

    private int countCoveredOnes(String code, int parityBit) {
        int ones = 0;

        for (int index = 0; index < code.length(); index++) {
            int position = index + 1;
            if ((position & parityBit) != 0 && code.charAt(index) == '1') {
                ones++;
            }
        }

        return ones;
    }
}
