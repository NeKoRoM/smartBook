package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class yp0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ao0 f161522a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Object f161523b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private String f161524c;

    public yp0(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        this.f161522a = localStorage;
        this.f161523b = new Object();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m143308a() {
        String str;
        synchronized (this.f161523b) {
            try {
                if (this.f161524c == null) {
                    this.f161524c = this.f161522a.mo134058d("YmadMauid");
                }
                str = this.f161524c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final void m143309a(@NotNull String mauid) {
        Intrinsics.m151744j(mauid, "mauid");
        synchronized (this.f161523b) {
            this.f161524c = mauid;
            this.f161522a.mo134051a("YmadMauid", mauid);
            Unit unit = Unit.f175455a;
        }
    }
}
