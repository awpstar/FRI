package su.freaktime.rustdesk.ui.utils;

import jiconfont.icons.google_material_design_icons.GoogleMaterialDesignIcons;
import jiconfont.swing.IconFontSwing;
import lombok.experimental.UtilityClass;
import su.freaktime.rustdesk.ui.config.ConfigArea;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@UtilityClass
public class RustDeskUiUtility {

    public void updateStatus(JLabel statusLabel, String status) {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setText(status);
        });
    }

    public void updateProgress(ConfigArea area, int progress) {
        area.getProgressBar().setValue(progress);
    }

    public JButton createMaterialButton(String text, GoogleMaterialDesignIcons icon, Color color) {
        JButton button = new JButton(text);
        button.setIcon(IconFontSwing.buildIcon(icon, 18, Color.WHITE));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

}
