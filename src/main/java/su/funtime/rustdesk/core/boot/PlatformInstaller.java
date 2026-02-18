package su.funtime.rustdesk.core.boot;

public interface PlatformInstaller {

    void install();
    void safeStart();
    void safeKillProcess();
    void reconfigure();

}
