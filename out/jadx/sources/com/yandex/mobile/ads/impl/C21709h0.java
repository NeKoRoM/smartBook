package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C21709h0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static C21759i0 m136870a() {
        C21759i0 c21759i0;
        C21759i0 c21759i1 = C21759i0.f153396g;
        if (c21759i1 != null) {
            return c21759i1;
        }
        synchronized (C21759i0.f153395f) {
            c21759i0 = C21759i0.f153396g;
            if (c21759i0 == null) {
                c21759i0 = new C21759i0();
                C21759i0.f153396g = c21759i0;
            }
        }
        return c21759i0;
    }
}
