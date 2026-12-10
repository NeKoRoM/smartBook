package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public final class mg2 {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static mg2 f155520b = new mg2();

    /* JADX INFO: renamed from: a */
    private Context f155521a;

    private mg2() {
    }

    /* JADX INFO: renamed from: a */
    public static mg2 m138888a() {
        return f155520b;
    }

    /* JADX INFO: renamed from: a */
    public final void m138889a(Context context) {
        this.f155521a = context != null ? context.getApplicationContext() : null;
    }

    /* JADX INFO: renamed from: b */
    public final Context m138890b() {
        return this.f155521a;
    }
}
