package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class qd0 {

    /* JADX INFO: renamed from: a */
    private final HashMap f157263a = new HashMap();

    /* JADX INFO: renamed from: b */
    @Nullable
    private Map<String, String> f157264b;

    /* JADX INFO: renamed from: a */
    public final synchronized Map<String, String> m140038a() {
        try {
            if (this.f157264b == null) {
                this.f157264b = Collections.unmodifiableMap(new HashMap(this.f157263a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f157264b;
    }
}
