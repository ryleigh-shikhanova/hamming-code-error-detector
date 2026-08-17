package io.github.ryleighshikhanova.hamming;

/**
 * Parity convention used by a Hamming code.
 */
public enum Parity {
    EVEN(0),
    ODD(1);

    private final int expectedRemainder;

    Parity(int expectedRemainder) {
        this.expectedRemainder = expectedRemainder;
    }

    int expectedRemainder() {
        return expectedRemainder;
    }
}
