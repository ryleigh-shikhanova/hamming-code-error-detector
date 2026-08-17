package io.github.ryleighshikhanova.hamming;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;

/**
 * Swing user interface for checking a Hamming code word.
 */
public final class HammingCodeFrame extends JFrame {
    private static final int HORIZONTAL_GAP = 8;
    private static final int VERTICAL_GAP = 10;

    private final HammingCodeDecoder decoder;
    private final JTextField codeField = new JTextField(24);
    private final JRadioButton evenParityButton = new JRadioButton("Even", true);
    private final JRadioButton oddParityButton = new JRadioButton("Odd");
    private final JLabel resultLabel = new JLabel("Enter a binary Hamming code word.");

    public HammingCodeFrame(HammingCodeDecoder decoder) {
        super("Hamming Code Error Detector");
        this.decoder = decoder;

        configureWindow();
        setContentPane(createContentPanel());
        pack();
        setLocationRelativeTo(null);
    }

    private void configureWindow() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(460, 230));
    }

    private JPanel createContentPanel() {
        JPanel content = new JPanel();
        content.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        content.add(new JLabel("Hamming code word"));
        content.add(Box.createVerticalStrut(4));
        content.add(codeField);
        content.add(Box.createVerticalStrut(VERTICAL_GAP));
        content.add(createParityPanel());
        content.add(Box.createVerticalStrut(VERTICAL_GAP));

        JButton checkButton = new JButton("Check code");
        checkButton.addActionListener(event -> checkCode());
        codeField.addActionListener(event -> checkCode());
        content.add(checkButton);

        content.add(Box.createVerticalStrut(VERTICAL_GAP));
        content.add(resultLabel);

        return content;
    }

    private JPanel createParityPanel() {
        ButtonGroup parityGroup = new ButtonGroup();
        parityGroup.add(evenParityButton);
        parityGroup.add(oddParityButton);

        JPanel panel = new JPanel(new BorderLayout(HORIZONTAL_GAP, 0));
        panel.add(new JLabel("Parity:"), BorderLayout.WEST);

        Box options = Box.createHorizontalBox();
        options.add(evenParityButton);
        options.add(Box.createHorizontalStrut(HORIZONTAL_GAP));
        options.add(oddParityButton);
        panel.add(options, BorderLayout.CENTER);

        return panel;
    }

    private void checkCode() {
        String code = codeField.getText().trim();
        Parity parity = oddParityButton.isSelected() ? Parity.ODD : Parity.EVEN;

        try {
            DecodeResult result = decoder.decode(code, parity);
            if (result.hasError()) {
                resultLabel.setText("Error indicated at bit #" + result.errorPosition() + ".");
            } else {
                resultLabel.setText("No error detected.");
            }
        } catch (IllegalArgumentException exception) {
            resultLabel.setText("Invalid input: " + exception.getMessage() + ".");
        }
    }
}
