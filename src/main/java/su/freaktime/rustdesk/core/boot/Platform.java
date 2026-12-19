package su.freaktime.rustdesk.core.boot;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import su.freaktime.rustdesk.ui.components.RustDeskComponents;
import su.freaktime.rustdesk.ui.utils.RustDeskUiUtility;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@AllArgsConstructor
@Getter
@Setter
public abstract class Platform {

    private final ExecutorService animateService = Executors.newFixedThreadPool(1);

    private RustDeskComponents components;
    private int currentProgress;

    public Future<?> animateProgress(long delay, int prevValue, int currentProgress) {
        return animateService.submit(() -> {
            for (int i = prevValue; i <= currentProgress; i++) {
                RustDeskUiUtility.updateProgress(components.getRustDeskInstallUI().getConfigArea(), i);
                this.setCurrentProgress(i);
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

}
