package io.github.ryleighshikhanova.hamming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HammingCodeDecoderTest {
    private final HammingCodeDecoder decoder = new HammingCodeDecoder();

    @Test
    void detectsNoErrorWithEvenParity() {
        DecodeResult result = decoder.decode("0110011", Parity.EVEN);

        assertFalse(result.hasError());
        assertEquals(0, result.syndrome());
    }

    @Test
    void identifiesSingleBitErrorWithEvenParity() {
        DecodeResult result = decoder.decode("0111011", Parity.EVEN);

        assertTrue(result.hasError());
        assertEquals(4, result.errorPosition());
    }

    @Test
    void supportsOddParity() {
        DecodeResult result = decoder.decode("0000001", Parity.ODD);

        assertFalse(result.hasError());
    }

    @Test
    void rejectsEmptyInput() {
        assertThrows(IllegalArgumentException.class,
                () -> decoder.decode("", Parity.EVEN));
    }

    @Test
    void rejectsNonBinaryInput() {
        assertThrows(IllegalArgumentException.class,
                () -> decoder.decode("01021", Parity.EVEN));
    }
}
