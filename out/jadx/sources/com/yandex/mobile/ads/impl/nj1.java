package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class nj1 extends oj1 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ks0 f155934a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ int f155935b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ byte[] f155936c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ int f155937d;

    nj1(ks0 ks0Var, byte[] bArr, int i3, int i4) {
        this.f155934a = ks0Var;
        this.f155935b = i3;
        this.f155936c = bArr;
        this.f155937d = i4;
    }

    @Override // com.yandex.mobile.ads.impl.oj1
    /* JADX INFO: renamed from: a */
    public final long mo139170a() {
        return this.f155935b;
    }

    @Override // com.yandex.mobile.ads.impl.oj1
    /* JADX INFO: renamed from: a */
    public final void mo139171a(@NotNull BufferedSink sink) throws IOException {
        Intrinsics.m151744j(sink, "sink");
        sink.write(this.f155936c, this.f155937d, this.f155935b);
    }

    @Override // com.yandex.mobile.ads.impl.oj1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ks0 mo139172b() {
        return this.f155934a;
    }
}
