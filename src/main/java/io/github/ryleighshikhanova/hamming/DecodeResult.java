package io.github.ryleighshikhanova.hamming;

/**
 * Result of evaluating the parity checks for a Hamming code word.
 *
 * @param syndrome zero when all parity checks pass; otherwise the position
 *                 indicated by the Hamming syndrome
 */
public record DecodeResult(int syndrome) {

    public DecodeResult {
        if (syndrome < 0) {
            throw new IllegalArgumentException("Syndrome cannot be negative");
        }
    }

    /**
     * Returns whether the parity checks indicate an error.
     */
    public boolean hasError() {
        return syndrome != 0;
    }

    /**
     * Returns the one-based bit position indicated by the syndrome.
     *
     * @throws IllegalStateException if no error is indicated
     */
    public int errorPosition() {
        if (!hasError()) {
            throw new IllegalStateException("No error position is available");
        }
        return syndrome;
    }
}
