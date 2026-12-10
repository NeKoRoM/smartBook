package com.google.android.datatransport.runtime.time;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes13.dex */
public class UptimeClock implements Clock {
    @Override // com.google.android.datatransport.runtime.time.Clock
    /* JADX INFO: renamed from: a */
    public long mo67133a() {
        return SystemClock.elapsedRealtime();
    }
}
