package su.funtime.rustdesk;

import jiconfont.icons.google_material_design_icons.GoogleMaterialDesignIcons;
import su.funtime.rustdesk.core.process.WindowsTaskManager;
import su.funtime.rustdesk.ui.config.ConfigArea;
import su.funtime.rustdesk.ui.components.RustDeskComponents;
import su.funtime.rustdesk.ui.components.RustDeskInstallUI;
import su.funtime.rustdesk.ui.models.UiButton;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class RustDeskInstaller extends JFrame {

    private ConfigArea configArea;

    public RustDeskInstaller() {
        this.configArea = new ConfigArea(
                new JTextArea(),
                new UiButton("Install RustDesk", GoogleMaterialDesignIcons.PLAY_ARROW),
                new JProgressBar(),
                new JLabel("Ready to install..."),
                "",
                "C:\\Temp",
                new Color(100, 11, 11),
                new Color(255, 87, 34),
                new Color(250, 250, 250),
                Color.WHITE,
                new Color(33, 33, 33),
                new Color(117, 117, 117)
        );

        RustDeskInstallUI installUI = new RustDeskInstallUI(this, this.configArea, null);
        installUI.setupMaterialDesign();

        RustDeskComponents components = new RustDeskComponents(this, installUI, "");
        components.initComponents();
        components.loadVersion();
    }

    public static void main(String[] args) {
        if (!isRunningAsAdmin()) {
            restartAsAdmin();
            return;
        }

        SwingUtilities.invokeLater(() -> {
            new RustDeskInstaller().setVisible(true);
        });
    }

    public static void copyResourceFromSubfolder(String resourcePath, String targetFolderPath) throws IOException {
        String fileName = Paths.get(resourcePath).getFileName().toString();
        Path targetDir = Paths.get(targetFolderPath);
        Files.createDirectories(targetDir);
        Path targetFile = targetDir.resolve(fileName);

        try (InputStream inputStream = RustDeskInstaller.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new FileNotFoundException("Resource not found: " + resourcePath);
            }

            Files.copy(inputStream, targetFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Resource copied to: " + targetFile);
        }
    }

    private static boolean isRunningAsAdmin() {
        try {
            Process process = Runtime.getRuntime().exec("net session");
            int exitCode = process.waitFor();
            return exitCode == 0;
        } catch (Exception e) {
            return false;
        }
    }

    private static void restartAsAdmin() {
        try {
            String jarPath = new File(
                    RustDeskInstaller.class.getProtectionDomain()
                            .getCodeSource().getLocation().toURI())
                    .getPath();

            String[] commands = {
                    "powershell.exe",
                    "-WindowStyle", "Hidden",  // Скрываем окно
                    "-NoProfile",               // Не загружаем профиль
                    "-Command",
                    "Start-Process java -Verb RunAs -WindowStyle Hidden -ArgumentList '-jar \"" +
                            jarPath + "\"'"
            };

            ProcessBuilder pb = new ProcessBuilder(commands);
            pb.redirectErrorStream(true);

            Process process = pb.start();
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}