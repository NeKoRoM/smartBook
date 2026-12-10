package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class qa0 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f157229b = new Object();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ao0 f157230a;

    public qa0(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        this.f157230a = localStorage;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m140015a(@Nullable C22881za c22881za) {
        String strM143530a;
        boolean z2 = false;
        if (c22881za == null || (strM143530a = c22881za.m143530a()) == null) {
            return false;
        }
        synchronized (f157229b) {
            String strMo134058d = this.f157230a.mo134058d("google_advertising_id_key");
            if (strMo134058d != null && !Intrinsics.m151739e(strM143530a, strMo134058d)) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m140016b(@Nullable C22881za c22881za) {
        String strMo134058d = this.f157230a.mo134058d("google_advertising_id_key");
        String strM143530a = c22881za != null ? c22881za.m143530a() : null;
        if (strMo134058d != null || strM143530a == null) {
            return;
        }
        this.f157230a.mo134051a("google_advertising_id_key", strM143530a);
    }
}
