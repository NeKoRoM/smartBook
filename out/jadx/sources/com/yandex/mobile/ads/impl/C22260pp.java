package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pp */
/* JADX INFO: loaded from: classes10.dex */
public final class C22260pp {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f156814a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private InterfaceC21386c3 f156815b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private c41 f156816c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private ay1 f156817d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final d00 f156818e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final sf1 f156819f;

    public C22260pp(@NotNull C21976l7 adResponse, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull c41 nativeMediaContent, @NotNull ay1 timeProviderContainer, @Nullable d00 d00Var, @NotNull en0 progressListener) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(progressListener, "progressListener");
        this.f156814a = adResponse;
        this.f156815b = adCompleteListener;
        this.f156816c = nativeMediaContent;
        this.f156817d = timeProviderContainer;
        this.f156818e = d00Var;
        this.f156819f = progressListener;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final y80 m139852a() {
        p51 p51VarM134710a = this.f156816c.m134710a();
        t61 t61VarM134711b = this.f156816c.m134711b();
        d00 d00Var = this.f156818e;
        if (Intrinsics.m151739e(d00Var != null ? d00Var.m135177e() : null, EnumC22216oy.f156525d.m139718a())) {
            return new k31(this.f156815b, this.f156817d, this.f156819f);
        }
        if (p51VarM134710a == null) {
            return t61VarM134711b != null ? new s61(t61VarM134711b, this.f156815b) : new k31(this.f156815b, this.f156817d, this.f156819f);
        }
        C21976l7<?> c21976l7 = this.f156814a;
        return new o51(c21976l7, p51VarM134710a, this.f156815b, this.f156819f, c21976l7.m138401G());
    }
}
