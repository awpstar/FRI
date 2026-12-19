package su.freaktime.rustdesk.core;

import lombok.AllArgsConstructor;
import su.freaktime.rustdesk.core.boot.PlatformInstaller;
import su.freaktime.rustdesk.core.platform.WindowsPlatform;
import su.freaktime.rustdesk.ui.components.RustDeskComponents;

@AllArgsConstructor
public class InstallRustDeskManager {

    private RustDeskComponents rustDeskComponents;

    public void call() {
        PlatformInstaller platformInstaller = new WindowsPlatform(rustDeskComponents, 0);
        platformInstaller.install();
    }

}
