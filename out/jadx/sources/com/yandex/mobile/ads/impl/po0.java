package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class po0 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f156806c = new Object();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vw0 f156807a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final nw0 f156808b;

    public po0() {
        this(0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ po0(int i3) {
        int i4 = vw0.f160338d;
        vw0 vw0VarM142255a = vw0.C22660a.m142255a();
        int i5 = nw0.f156046d;
        this(vw0VarM142255a, nw0.C22149a.m139259a());
    }

    public po0(@NotNull vw0 sdkLogsCollector, @NotNull nw0 networkLogsCollector) {
        Intrinsics.m151744j(sdkLogsCollector, "sdkLogsCollector");
        Intrinsics.m151744j(networkLogsCollector, "networkLogsCollector");
        this.f156807a = sdkLogsCollector;
        this.f156808b = networkLogsCollector;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21296av m139849a() {
        C21296av c21296av;
        synchronized (f156806c) {
            c21296av = !lw0.f155242a.m138663a() ? null : new C21296av(this.f156807a.m142254d(), this.f156808b.m139258d());
        }
        return c21296av;
    }
}
