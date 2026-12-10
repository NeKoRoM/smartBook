package com.facebook.ads.redexgen.core;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jm */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lcom/instagram/common/time/IntervalClock;", "Lcom/facebook/common/time/MonotonicClock;", "()V", "now", "", "nowNanos", "fbandroid.java.com.instagram.common.time.time_AN"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class C8247Jm implements InterfaceC8816T0 {
    @Override // com.facebook.ads.redexgen.core.InterfaceC8816T0
    public final long AAy() {
        return SystemClock.elapsedRealtime();
    }
}
