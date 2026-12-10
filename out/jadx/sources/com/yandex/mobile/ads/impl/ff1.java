package com.yandex.mobile.ads.impl;

import android.app.Application;
import android.os.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ff1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22474t0 f152385a = new C22474t0();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m136169a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        this.f152385a.getClass();
        return C22474t0.m140915b();
    }
}
