package su.freaktime.rustdesk.ui.config;

import lombok.AllArgsConstructor;
import lombok.Getter;
import su.freaktime.rustdesk.ui.models.UiButton;

import javax.swing.*;
import java.awt.*;

@AllArgsConstructor
@Getter
public class ConfigArea {

    private JTextArea logArea;
    private UiButton installButton;
    private JProgressBar progressBar;
    private JLabel statusLabel;
    private String rustdeskVersion;
    private String tempDir;

    private Color primaryColor;
    private Color secondaryColor;
    private Color backgroundColor;
    private Color cardColor;
    private Color textPrimary;
    private Color textSecondary;

}
