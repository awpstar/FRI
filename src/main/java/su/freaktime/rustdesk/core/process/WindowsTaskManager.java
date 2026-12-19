package su.freaktime.rustdesk.core.process;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class WindowsTaskManager {

    public void startRustDesk() {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", "start", "\"\"", "\"C:\\Program Files\\RustDesk\\rustdesk.exe\"");
            processBuilder.directory(new File("C:\\Program Files\\RustDesk"));
            processBuilder.start();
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

            ProcessBuilder processBuilder = new ProcessBuilder(commands);
            Process process = processBuilder.start();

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
            ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", "tasklist | findstr rustdesk");
            Process process = processBuilder.start();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                return reader.readLine() != null;
            }

        } catch (IOException exception) {
            exception.printStackTrace();
            return false;
        }
    }

}
