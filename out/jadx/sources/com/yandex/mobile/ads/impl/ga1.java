package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ga1 extends IOException {

    /* JADX INFO: renamed from: b */
    public final boolean f152731b;

    /* JADX INFO: renamed from: c */
    public final int f152732c;

    protected ga1(@Nullable String str, @Nullable Exception exc, boolean z2, int i3) {
        super(str, exc);
        this.f152731b = z2;
        this.f152732c = i3;
    }

    /* JADX INFO: renamed from: a */
    public static ga1 m136629a(@Nullable String str) {
        return new ga1(str, null, false, 1);
    }

    /* JADX INFO: renamed from: a */
    public static ga1 m136630a(@Nullable String str, @Nullable Exception exc) {
        return new ga1(str, exc, true, 1);
    }

    /* JADX INFO: renamed from: a */
    public static ga1 m136631a(@Nullable String str, @Nullable IllegalArgumentException illegalArgumentException) {
        return new ga1(str, illegalArgumentException, true, 0);
    }
}
