package com.google.android.exoplayer2;

import android.os.PowerManager;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class WakeLockManager {

    /* JADX INFO: renamed from: a */
    private PowerManager.WakeLock f74291a;

    /* JADX INFO: renamed from: b */
    private boolean f74292b;

    /* JADX INFO: renamed from: c */
    private boolean f74293c;

    /* JADX INFO: renamed from: b */
    private void m68315b() {
        PowerManager.WakeLock wakeLock = this.f74291a;
        if (wakeLock == null) {
            return;
        }
        if (this.f74292b && this.f74293c) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m68316a(boolean z2) {
        this.f74293c = z2;
        m68315b();
    }
}
