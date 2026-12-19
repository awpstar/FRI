package su.freaktime.rustdesk.ui.components;

import lombok.AllArgsConstructor;
import lombok.Getter;
import su.freaktime.rustdesk.core.InstallRustDeskManager;
import su.freaktime.rustdesk.core.utils.WindowsUtils;
import su.freaktime.rustdesk.ui.config.ConfigArea;
import su.freaktime.rustdesk.ui.utils.RustDeskUiUtility;

import javax.swing.*;
import java.awt.*;
import java.net.HttpURLConnection;
import java.net.URL;

@AllArgsConstructor
@Getter
public class RustDeskComponents {

    private JFrame screen;
    private RustDeskInstallUI rustDeskInstallUI;
    private String rustDeskVersion;

    public void initComponents() {
        this.screen.setLayout(new BorderLayout(0, 0));

        JPanel headerPanel = this.rustDeskInstallUI.createHeaderPanel();
        this.screen.add(headerPanel, BorderLayout.NORTH);

        JPanel centerPanel = this.rustDeskInstallUI.createCenterPanel();
        this.screen.add(centerPanel, BorderLayout.CENTER);

        InstallRustDeskManager installRustDeskManager = new InstallRustDeskManager(this);
        JPanel footerPanel = this.rustDeskInstallUI.createFooterPanel(click -> {
            installRustDeskManager.call();
        });

        this.screen.add(footerPanel, BorderLayout.SOUTH);
    }

    public void writeLog(String message) {
        SwingUtilities.invokeLater(() -> {
            ConfigArea configArea = rustDeskInstallUI.getConfigArea();

            configArea.getLogArea().append(message + "\n");
            configArea.getLogArea().setCaretPosition(configArea.getLogArea().getDocument().getLength());
        });
    }

    public void loadVersion() {
        new Thread(() -> {
            ConfigArea configArea = rustDeskInstallUI.getConfigArea();

            try {
                RustDeskUiUtility.updateStatus(configArea.getStatusLabel(), "Загрузка...");
                this.writeLog("Проверяем последнюю версию RustDesk...");

                URL url = new URL("https://github.com/rustdesk/rustdesk/releases/latest");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setInstanceFollowRedirects(false);
                connection.connect();

                String redirectUrl = connection.getHeaderField("Location");
                if (redirectUrl != null) {
                    String version = redirectUrl.substring(redirectUrl.lastIndexOf('/') + 1).replace("v", "");
                    WindowsUtils.rustdeskVersion = version;

                    this.writeLog("- Найдена последняя версия RustDesk: " + version);
                    RustDeskUiUtility.updateStatus(configArea.getStatusLabel(), "Последняя версия: " + version);
                }
            } catch (Exception e) {
                this.writeLog("- Ошибка проверки версии: " + e.getMessage());
                RustDeskUiUtility.updateStatus(configArea.getStatusLabel(),"Ошибка проверки версии");
            }
        }).start();
    }

}
