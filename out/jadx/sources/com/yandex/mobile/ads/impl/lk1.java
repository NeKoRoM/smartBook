package com.yandex.mobile.ads.impl;

import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class lk1 extends mk1 {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ks0 f155167b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ long f155168c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ BufferedSource f155169d;

    lk1(long j3, ks0 ks0Var, Buffer buffer) {
        this.f155167b = ks0Var;
        this.f155168c = j3;
        this.f155169d = buffer;
    }

    @Override // com.yandex.mobile.ads.impl.mk1
    /* JADX INFO: renamed from: a */
    public final long mo138615a() {
        return this.f155168c;
    }

    @Override // com.yandex.mobile.ads.impl.mk1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ks0 mo138616b() {
        return this.f155167b;
    }

    @Override // com.yandex.mobile.ads.impl.mk1
    @NotNull
    /* JADX INFO: renamed from: c */
    public final BufferedSource mo138617c() {
        return this.f155169d;
    }
}
