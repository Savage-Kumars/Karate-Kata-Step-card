import javax.swing.*;
import java.awt.*;

public class KataStepCards {

    static final String[] STEPS = {
        "Step 1: Ready Stance (Yoi)",
        "Step 2: Low Block (Gedan Barai)",
        "Step 3: Reverse Punch (Gyaku-zuki)",
        "Step 4: Rising Block (Age-uke)",
        "Step 5: Front Kick (Mae-geri)",
        "Step 6: Knife-hand Block (Shuto-uke)",
        "Step 7: Side Punch (Yoko-zuki)",
        "Step 8: Return to Ready (Naore)"
    };

    static int current = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Karate Kata Step Cards");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(480, 300);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout(10, 10));

            // --- Card Display ---
            JLabel cardLabel = new JLabel(STEPS[0], SwingConstants.CENTER);
            cardLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
            cardLabel.setOpaque(true);
            cardLabel.setBackground(new Color(0xF5F5F5));
            cardLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xCCCCCC), 2),
                BorderFactory.createEmptyBorder(30, 20, 30, 20)
            ));

            // --- Status Label ---
            JLabel statusLabel = new JLabel(status(), SwingConstants.CENTER);
            statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
            statusLabel.setForeground(new Color(0x555555));

            // --- Buttons ---
            JButton prevBtn = new JButton("◀ Previous");
            JButton nextBtn = new JButton("Next ▶");
            JButton doneBtn = new JButton("Done / Reset");

            prevBtn.setEnabled(false);

            Runnable refresh = () -> {
                cardLabel.setText(STEPS[current]);
                statusLabel.setText(status());
                prevBtn.setEnabled(current > 0);
                nextBtn.setEnabled(current < STEPS.length - 1);
            };

            prevBtn.addActionListener(e -> { current--; refresh.run(); });
            nextBtn.addActionListener(e -> { current++; refresh.run(); });
            doneBtn.addActionListener(e -> {
                current = 0;
                refresh.run();
                JOptionPane.showMessageDialog(frame,
                    "Kata complete! Resetting to Step 1.", "Done", JOptionPane.INFORMATION_MESSAGE);
            });

            // --- Nav Panel ---
            JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
            navPanel.add(prevBtn);
            navPanel.add(nextBtn);
            navPanel.add(doneBtn);

            // --- South Panel ---
            JPanel southPanel = new JPanel(new BorderLayout());
            southPanel.add(statusLabel, BorderLayout.NORTH);
            southPanel.add(navPanel, BorderLayout.CENTER);

            frame.add(cardLabel, BorderLayout.CENTER);
            frame.add(southPanel, BorderLayout.SOUTH);
            frame.getRootPane().setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));

            frame.setVisible(true);
        });
    }

    static String status() {
        return "Step " + (current + 1) + " of " + STEPS.length;
    }
}
