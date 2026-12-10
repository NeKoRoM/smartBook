package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class xp0 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f161025c = new Object();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yp0 f161026a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wp0 f161027b;

    public xp0(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        this.f161026a = new yp0(localStorage);
        this.f161027b = new wp0();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142811a() {
        String strM143308a;
        synchronized (f161025c) {
            strM143308a = this.f161026a.m143308a();
            if (strM143308a == null) {
                this.f161027b.getClass();
                strM143308a = wp0.m142483a();
                this.f161026a.m143309a(strM143308a);
            }
        }
        return strM143308a;
    }
}
