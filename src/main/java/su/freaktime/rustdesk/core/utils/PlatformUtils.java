package su.freaktime.rustdesk.core.utils;

import lombok.experimental.UtilityClass;

import java.io.File;

@UtilityClass
public class PlatformUtils {

    public boolean isRustDeskInstalled(String path) {
        File rustdeskExe = new File(path);
        return rustdeskExe.exists();
    }

}
