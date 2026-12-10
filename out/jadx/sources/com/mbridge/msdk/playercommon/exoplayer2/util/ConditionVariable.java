package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes7.dex */
public final class ConditionVariable {
    private boolean isOpen;

    public final synchronized void block() throws InterruptedException {
        while (!this.isOpen) {
            wait();
        }
    }

    public final synchronized boolean block(long j3) throws InterruptedException {
        boolean z2;
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        long j4 = j3 + jElapsedRealtime;
        while (true) {
            z2 = this.isOpen;
            if (z2 || jElapsedRealtime >= j4) {
                break;
            }
            wait(j4 - jElapsedRealtime);
            jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        }
        return z2;
    }

    public final synchronized boolean close() {
        boolean z2;
        z2 = this.isOpen;
        this.isOpen = false;
        return z2;
    }

    public final synchronized boolean open() {
        if (this.isOpen) {
            return false;
        }
        this.isOpen = true;
        notifyAll();
        return true;
    }
}
