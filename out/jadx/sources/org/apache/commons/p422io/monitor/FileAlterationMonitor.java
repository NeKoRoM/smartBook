package org.apache.commons.p422io.monitor;

import java.time.Duration;
import java.util.List;
import java.util.function.Consumer;
import org.apache.commons.p422io.ThreadUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class FileAlterationMonitor implements Runnable {

    /* JADX INFO: renamed from: f */
    private static final FileAlterationObserver[] f185131f = new FileAlterationObserver[0];

    /* JADX INFO: renamed from: b */
    private final long f185132b;

    /* JADX INFO: renamed from: c */
    private final List f185133c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f185134d;

    @Override // java.lang.Runnable
    public void run() {
        while (this.f185134d) {
            this.f185133c.forEach(new Consumer() { // from class: org.apache.commons.io.monitor.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((FileAlterationObserver) obj).m162867i();
                }
            });
            if (!this.f185134d) {
                return;
            } else {
                try {
                    ThreadUtils.m162288b(Duration.ofMillis(this.f185132b));
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
