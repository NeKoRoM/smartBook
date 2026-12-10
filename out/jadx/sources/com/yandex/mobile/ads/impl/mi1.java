package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class mi1 implements li1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private Long f155548a;

    @Override // com.yandex.mobile.ads.impl.li1
    /* JADX INFO: renamed from: a */
    public final void mo138587a() {
        this.f155548a = Long.valueOf(SystemClock.elapsedRealtime());
    }

    @Override // com.yandex.mobile.ads.impl.li1
    /* JADX INFO: renamed from: b */
    public final long mo138588b() {
        Long l2 = this.f155548a;
        if (l2 == null) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - l2.longValue();
    }
}
