package com.group_ib.sdk;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.group_ib.sdk.a1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C12509a1 extends AbstractC12595t0 {
    public C12509a1(MobileSdkService mobileSdkService) {
        super(mobileSdkService, 17, 0L);
    }

    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: a */
    public final void mo88982a(C12568m1 c12568m1) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c12568m1.put("UptimeMillis", new C12568m1.a(String.valueOf(jUptimeMillis)));
        c12568m1.put("RealtimeElapsedNanos", new C12568m1.a(String.valueOf(jElapsedRealtimeNanos)));
        c12568m1.put("TimestampMillis", new C12568m1.a(String.valueOf(jCurrentTimeMillis)));
    }
}
