package com.mbridge.msdk.foundation.tools;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.aa */
/* JADX INFO: loaded from: classes10.dex */
public final class C16484aa {
    /* JADX INFO: renamed from: a */
    public static final long m112884a() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis > 0) {
                return (jCurrentTimeMillis / 10) * 10;
            }
        } catch (Exception unused) {
        }
        return 0L;
    }
}
