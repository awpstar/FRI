package su.freaktime.rustdesk.core.boot;

public interface PlatformInstaller {

    void install();
    void safeStart();
    void safeKillProcess();
    void reconfigure();

}
