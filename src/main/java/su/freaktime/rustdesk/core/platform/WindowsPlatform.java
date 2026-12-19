package su.freaktime.rustdesk.core.platform;

import su.freaktime.rustdesk.RustDeskInstaller;
import su.freaktime.rustdesk.core.boot.Platform;
import su.freaktime.rustdesk.core.boot.PlatformInstaller;
import su.freaktime.rustdesk.core.process.WindowsTaskManager;
import su.freaktime.rustdesk.core.utils.PlatformUtils;
import su.freaktime.rustdesk.core.utils.WindowsUtils;
import su.freaktime.rustdesk.ui.components.RustDeskComponents;
import su.freaktime.rustdesk.ui.utils.RustDeskUiUtility;

import javax.swing.*;
import java.io.IOException;
import java.util.concurrent.Future;

public class WindowsPlatform extends Platform implements PlatformInstaller {

    private WindowsTaskManager windowsTaskManager;
    private String WINDOWS_PATH = "C:\\Program Files\\RustDesk\\rustdesk.exe";
    private Future<?> thread;
    private Thread lastThread;

    public WindowsPlatform(RustDeskComponents ui, int currentProgress) {
        super(ui, currentProgress);
        this.windowsTaskManager = new WindowsTaskManager();
    }

    @Override
    public void install() {
        JButton installButton = this.getComponents()
                .getRustDeskInstallUI()
                .getInstallButton();
        installButton.setEnabled(false);
        installButton.setText("Установка...");

        if (!WindowsUtils.isAdmin()) {
            installButton.setText("Запрашиваем права...");
            this.getComponents().writeLog("Недостаточно прав для установки RustDesk. Откройте приложение от имени администратора.");
            RustDeskUiUtility.updateStatus(this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(), "Недостаточно прав");
            return;
        }

        if (PlatformUtils.isRustDeskInstalled(WINDOWS_PATH)) {
            this.restartAnimate(10, 100);
            this.getComponents().writeLog("RustDesk уже установлен на вашем ПК. Настраиваем конфигурацию RustDesk.");
            RustDeskUiUtility.updateStatus(this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(), "Настройка...");
            this.reconfigure();
        } else {
            new Thread(() -> {
                String tempDir = this.getComponents().getRustDeskInstallUI().getConfigArea().getTempDir();
                this.getComponents().writeLog("Начинаем установку RustDesk.");
                RustDeskUiUtility.updateStatus(this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(), "Установка RustDesk...");
                try {
                    this.restartAnimate(1000, 15);

                    WindowsUtils.downloadRustDesk(tempDir, response -> {
                        try {
                            if (!this.thread.isCancelled()) {
                                this.thread.cancel(true);
                            }

                            this.restartAnimate(1000, 50);
                            WindowsUtils.installRustDeskSilent(tempDir);
                            this.reconfigure();
                        }
                        catch (Exception exception) {
                            this.getComponents().writeLog("Не удалось установить RustDesk. Ошибка: " +  exception.getMessage());
                            RustDeskUiUtility.updateStatus(this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(), "Ошибка установки...");

                            installButton.setText("Установить...");
                            installButton.setEnabled(true);
                        }
                    });
                }
                catch (Exception exception) {
                    this.getComponents().writeLog("Не удалось установить RustDesk. Ошибка: " +  exception.getMessage());
                    RustDeskUiUtility.updateStatus(this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(), "Ошибка установки...");

                    installButton.setText("Установить...");
                    installButton.setEnabled(true);
                }
            }).start();
        }
    }

    @Override
    public void safeStart() {
        if (!this.thread.isCancelled()) {
            this.thread.cancel(true);
        }

        this.getComponents().writeLog("Запускаем процесс RustDesk...");
        windowsTaskManager.startRustDesk();

        this.sleep(2000);
        this.restartAnimate(15, 100);
    }

    @Override
    public void safeKillProcess() {
        if (!this.thread.isCancelled()) {
            this.thread.cancel(true);
        }

        this.getComponents().writeLog("Завершаем процесс RustDesk...");
        windowsTaskManager.forceKillRustDeskWindows();

        this.sleep(2000);
        this.restartAnimate(30, 100);
    }

    @Override
    public void reconfigure() {
        new Thread(() -> {
            if (windowsTaskManager.isRustDeskRunning()) {
                this.safeKillProcess();
            }

            boolean isNotClosed = windowsTaskManager.isRustDeskRunning();
            if (isNotClosed) {
                this.getComponents().writeLog("----------------------------------");
                this.getComponents().writeLog("Ошибка настройки возможно вы прервали процедуру настройки.");
                this.getComponents().writeLog("Для корректной работы приложения необходимо:");
                this.getComponents().writeLog("- Согласиться с завершением приложения RustDesk.");
                this.getComponents().writeLog("----------------------------------");

                RustDeskUiUtility.updateStatus(this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(), "Ошибка настройки.");
                this.setCurrentProgress(0);

                JButton installButton = this.getComponents()
                        .getRustDeskInstallUI()
                        .getInstallButton();
                installButton.setEnabled(true);
                installButton.setText("Установить");

                if (lastThread.isAlive()) {
                    lastThread.stop();
                }

                return;
            }

            this.safeStart();
            this.safeKillProcess();
            this.moveConfig();

            while (this.getCurrentProgress() < 100) {
                if (!this.thread.isCancelled() && this.getCurrentProgress() >= 100) {
                    this.safeStart();
                    this.getComponents().writeLog("--------------------");
                    this.getComponents().writeLog(
                            ",------.,------. ,------.  ,---.  ,--. ,--.,--------.,--.,--.   ,--.,------. \n" +
                            "|  .---'|  .--. '|  .---' '  O  ' |  .'   /'--.  .--'|  ||   `.'   ||  .---' \n" +
                            "|  `--, |  '--'.'|  `--,  |  .-.  |  .   '    |  |   |  ||  |'.'|  ||  `--,  \n" +
                            "|  |`   |  |'  ' |  `---. |  | |  |  |'   '   |  |   |  ||  |   |  ||  `---. \n" +
                            "`--'    `--' '--'`------' `--' `--'`--' '--'  `--'   `--'`--'   `--'`------'"
                    );
                    this.getComponents().writeLog("--------------------");
                    this.getComponents().writeLog("- Установка RustDesk завершена.");
                    this.getComponents().writeLog("- Настройка RustDesk завершена.");
                    this.getComponents().writeLog("");
                    this.getComponents().writeLog("- Вы можете завершить работу данного приложения.");
                    this.getComponents().writeLog("--------------------");

                    RustDeskUiUtility.updateStatus(this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(), "Настройка завершена.");
                    this.thread.cancel(true);
                }
            }
        }).start();
    }

    public void moveConfig() {
        try {
            this.getComponents().writeLog("Производим настройку RustDesk...");

            RustDeskInstaller.copyResourceFromSubfolder(
                    "RustDesk2.toml",
                    WindowsUtils.getRustDeskAppDataPath() + "\\config"
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void restartAnimate(long delay, int progressStop) {
        System.out.println(this.getCurrentProgress());
        this.thread = this.animateProgress(delay, this.getCurrentProgress(), progressStop);
    }

    private void sleep(long timeoutMillis) {
        try {
            long startTime = System.currentTimeMillis();
            long endTime = startTime + timeoutMillis;

            while (System.currentTimeMillis() < endTime) {
                long remaining = endTime - System.currentTimeMillis();
                long remainingSeconds = remaining / 1000;

                RustDeskUiUtility.updateStatus(
                        this.getComponents().getRustDeskInstallUI().getConfigArea().getStatusLabel(),
                        "Подождите " + remainingSeconds + " " + getDeclension(remainingSeconds, "секунду", "секунды", "секунд")
                );
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getDeclension(long number, String form1, String form2, String form3) {
        long lastDigit = number % 10;
        long lastTwoDigits = number % 100;

        // Исключение для 11-19
        if (lastTwoDigits >= 11 && lastTwoDigits <= 19) {
            return form3;
        }

        if (lastDigit == 1) {
            return form1;
        }

        if (lastDigit >= 2 && lastDigit <= 4) {
            return form2;
        }

        return form3;
    }

}
