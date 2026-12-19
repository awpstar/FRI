package su.freaktime.rustdesk.ui.components;

import com.formdev.flatlaf.FlatLightLaf;
import jiconfont.icons.google_material_design_icons.GoogleMaterialDesignIcons;
import jiconfont.swing.IconFontSwing;
import lombok.AllArgsConstructor;
import lombok.Getter;
import su.freaktime.rustdesk.ui.config.ConfigArea;
import su.freaktime.rustdesk.ui.utils.RustDeskUiUtility;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

@AllArgsConstructor
@Getter
public class RustDeskInstallUI {

    private JFrame screen;
    private ConfigArea configArea;
    private JButton installButton;

    /**
       * Add header panel to UI interface
     */
    public JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(this.configArea.getPrimaryColor());
        panel.setBorder(new EmptyBorder(20, 30, 20, 30));
        panel.setPreferredSize(new Dimension(this.screen.getWidth(), 85));

        JLabel titleLabel = new JLabel("FreakTime");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.NORTH);

        panel.add(textPanel, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Add center panel to UI interface
     */
    public JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(this.configArea.getBackgroundColor());

        JPanel logCard = createLogCard();
        panel.add(logCard, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Add footer to UI interface
     */
    public JPanel createFooterPanel(ActionListener replyInstall) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 20, 20, 20));
        panel.setBackground(this.configArea.getBackgroundColor());

        JLabel statusLabel = this.configArea.getStatusLabel();
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(this.configArea.getTextSecondary());

        JProgressBar progressBar = this.configArea.getProgressBar();
        progressBar.setPreferredSize(new Dimension(this.screen.getWidth(), 8));
        progressBar.setBorderPainted(false);
        progressBar.setBackground(new Color(224, 224, 224));
        progressBar.setForeground(this.configArea.getPrimaryColor());
        progressBar.setStringPainted(true);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);

        this.installButton = RustDeskUiUtility.createMaterialButton(
                "Установить",
                GoogleMaterialDesignIcons.PLAY_ARROW,
                this.configArea.getPrimaryColor()
        );
        installButton.addActionListener(replyInstall);

        JButton cancelButton = RustDeskUiUtility.createMaterialButton(
                "Выйти",
                GoogleMaterialDesignIcons.CLOSE,
                this.configArea.getSecondaryColor()
        );
        cancelButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(installButton);
        buttonPanel.add(cancelButton);

        JPanel progressPanel = new JPanel(new BorderLayout(5, 5));
        progressPanel.setOpaque(false);
        progressPanel.add(statusLabel, BorderLayout.NORTH);
        progressPanel.add(progressBar, BorderLayout.CENTER);

        panel.add(progressPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);

        return panel;
    }

    public void setupMaterialDesign() {
        FlatLightLaf.setup();
        IconFontSwing.register(GoogleMaterialDesignIcons.getIconFont());
        this.screen.setTitle("FreakTime - Установка RustDesk");
        this.screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.screen.setSize(800, 700);
        this.screen.setLocationRelativeTo(null);
        this.screen.getContentPane().setBackground(this.configArea.getBackgroundColor());
        this.screen.setIconImage(createIconImage(GoogleMaterialDesignIcons.DESKTOP_WINDOWS, this.configArea.getPrimaryColor(), 32));
    }

    private JPanel createLogCard() {
        JPanel card = createCardPanel();
        card.setLayout(new BorderLayout());

        JLabel logTitle = new JLabel("Лог установки");
        logTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logTitle.setForeground(this.configArea.getTextPrimary());
        logTitle.setBorder(new EmptyBorder(0, 0, 10, 0));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(logTitle, BorderLayout.WEST);

        JTextArea logArea = this.configArea.getLogArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        logArea.setBackground(new Color(250, 250, 250));
        logArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(240, 240, 240)));

        card.add(headerPanel, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        return card;
    }

    private JPanel createCardPanel() {
        JPanel card = new JPanel();
        card.setBackground(this.configArea.getCardColor());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(240, 240, 240)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        return card;
    }

    private Image createIconImage(GoogleMaterialDesignIcons icon, Color color, int size) {
        Icon iconObj = IconFontSwing.buildIcon(icon, size, color);
        Image image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics g = image.getGraphics();
        iconObj.paintIcon(null, g, 0, 0);
        g.dispose();
        return image;
    }

}
