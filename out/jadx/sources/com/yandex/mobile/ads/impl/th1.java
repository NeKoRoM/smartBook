package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class th1 extends mk1 {

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f158777b;

    /* JADX INFO: renamed from: c */
    private final long f158778c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final BufferedSource f158779d;

    public th1(@Nullable String str, long j3, @NotNull BufferedSource source) {
        Intrinsics.m151744j(source, "source");
        this.f158777b = str;
        this.f158778c = j3;
        this.f158779d = source;
    }

    @Override // com.yandex.mobile.ads.impl.mk1
    /* JADX INFO: renamed from: a */
    public final long mo138615a() {
        return this.f158778c;
    }

    @Override // com.yandex.mobile.ads.impl.mk1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ks0 mo138616b() {
        String str = this.f158777b;
        if (str != null) {
            int i3 = ks0.f154772d;
            Intrinsics.m151744j(str, "<this>");
            try {
                return ks0.C21953a.m138312a(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.mk1
    @NotNull
    /* JADX INFO: renamed from: c */
    public final BufferedSource mo138617c() {
        return this.f158779d;
    }
}
