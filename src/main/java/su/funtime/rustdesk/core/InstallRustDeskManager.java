package su.funtime.rustdesk.core;

import lombok.AllArgsConstructor;
import su.funtime.rustdesk.core.boot.PlatformInstaller;
import su.funtime.rustdesk.core.platform.WindowsPlatform;
import su.funtime.rustdesk.ui.components.RustDeskComponents;

@AllArgsConstructor
public class InstallRustDeskManager {

    private RustDeskComponents rustDeskComponents;

    public void call() {
        PlatformInstaller platformInstaller = new WindowsPlatform(rustDeskComponents, 0);
        platformInstaller.install();
    }

}
