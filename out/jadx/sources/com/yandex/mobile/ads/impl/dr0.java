package com.yandex.mobile.ads.impl;

import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class dr0 extends sq0 {
    public dr0(IllegalStateException illegalStateException, @Nullable tq0 tq0Var, @Nullable Surface surface) {
        super(illegalStateException, tq0Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
    }
}
