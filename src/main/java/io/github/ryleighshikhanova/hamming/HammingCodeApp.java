package io.github.ryleighshikhanova.hamming;

import javax.swing.SwingUtilities;

/**
 * Application entry point.
 */
public final class HammingCodeApp {
    private HammingCodeApp() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HammingCodeFrame frame = new HammingCodeFrame(new HammingCodeDecoder());
            frame.setVisible(true);
        });
    }
}
