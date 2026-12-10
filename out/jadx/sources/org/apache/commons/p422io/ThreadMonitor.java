package org.apache.commons.p422io;

import java.time.Duration;

/* JADX INFO: loaded from: classes10.dex */
final class ThreadMonitor implements Runnable {

    /* JADX INFO: renamed from: b */
    private final Thread f184660b;

    /* JADX INFO: renamed from: c */
    private final Duration f184661c;

    @Override // java.lang.Runnable
    public void run() {
        try {
            ThreadUtils.m162288b(this.f184661c);
            this.f184660b.interrupt();
        } catch (InterruptedException unused) {
        }
    }
}
