package su.funtime.rustdesk.core.utils;

import lombok.experimental.UtilityClass;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Consumer;

@UtilityClass
public class WindowsUtils {

    public static String rustdeskVersion = "";

    public boolean isAdmin() {
        try {
            String command = "net session >nul 2>&1";
            Process process = Runtime.getRuntime().exec("cmd /c " + command);
            return process.waitFor() == 0;
        } catch (Exception e) {
            return false;
        }
    }

    public static String getRustDeskAppDataPath() {
        String appData = System.getenv("APPDATA");
        if (appData == null) {
            appData = System.getProperty("user.home") + "\\AppData\\Roaming";
        }
        return appData + "\\RustDesk";
    }

    public void installRustDeskSilent(String tempDir) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(tempDir + "\\rustdesk.exe", "--silent-install");
        pb.directory(new File(tempDir));
        Process process = pb.start();
        process.waitFor();
        Thread.sleep(10000);
    }

    public void downloadRustDesk(String tempDir, Consumer<Boolean> reply) throws Exception {
        Path tempPath = Paths.get(tempDir);
        if (!Files.exists(tempPath)) {
            Files.createDirectories(tempPath);
        }

        String downloadUrl = "https://github.com/rustdesk/rustdesk/releases/download/" +
                rustdeskVersion + "/rustdesk-" + rustdeskVersion + "-x86_64.exe";

        URL url = new URL(downloadUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        try (InputStream in = connection.getInputStream();
             FileOutputStream out = new FileOutputStream(tempDir + "\\rustdesk.exe")) {

            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }

        reply.accept(true);
    }

}
