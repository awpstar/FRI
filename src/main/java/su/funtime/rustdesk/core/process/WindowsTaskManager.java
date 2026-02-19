package su.funtime.rustdesk.core.process;

import su.funtime.rustdesk.RustDeskInstaller;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class WindowsTaskManager {

    public void startRustDesk() {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "start", "\"\"", "\"C:\\Program Files\\RustDesk\\rustdesk.exe\"");
            pb.directory(new File("C:\\Program Files\\RustDesk"));
            pb.start();
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public void forceKillRustDeskWindows() {
        try {
            String[] commands = {
                    "cmd.exe",
                    "/c",
                    "taskkill /F /IM rustdesk.exe && " +
                            "taskkill /F /IM rustdesk-service.exe && " +
                            "taskkill /F /IM rustdesk_svc.exe"
            };

            ProcessBuilder pb = new ProcessBuilder(commands);
            Process process = pb.start();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public boolean isRustDeskRunning() {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "tasklist | findstr rustdesk");
            Process process = pb.start();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                return reader.readLine() != null;
            }

        } catch (IOException exception) {
            exception.printStackTrace();
            return false;
        }
    }

}
