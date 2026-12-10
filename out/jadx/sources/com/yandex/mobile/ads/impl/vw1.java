package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class vw1 implements InterfaceC22899zm {
    protected vw1() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22899zm
    /* JADX INFO: renamed from: a */
    public final long mo142256a() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22899zm
    /* JADX INFO: renamed from: a */
    public final eb0 mo142257a(Looper looper, @Nullable Handler.Callback callback) {
        return new xw1(new Handler(looper, callback));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22899zm
    /* JADX INFO: renamed from: b */
    public final long mo142258b() {
        return SystemClock.elapsedRealtime();
    }
}
