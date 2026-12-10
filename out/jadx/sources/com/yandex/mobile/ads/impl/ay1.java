package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ay1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rf1 f150148a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22417s1 f150149b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22718ww f150150c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC21285an f150151d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22326qn f150152e;

    public /* synthetic */ ay1(rf1 rf1Var, InterfaceC22417s1 interfaceC22417s1, InterfaceC22718ww interfaceC22718ww, InterfaceC21285an interfaceC21285an) {
        this(rf1Var, interfaceC22417s1, interfaceC22718ww, interfaceC21285an, new C22326qn());
    }

    public ay1(@NotNull rf1 progressIncrementer, @NotNull InterfaceC22417s1 adBlockDurationProvider, @NotNull InterfaceC22718ww defaultContentDelayProvider, @NotNull InterfaceC21285an closableAdChecker, @NotNull C22326qn closeTimerProgressIncrementer) {
        Intrinsics.m151744j(progressIncrementer, "progressIncrementer");
        Intrinsics.m151744j(adBlockDurationProvider, "adBlockDurationProvider");
        Intrinsics.m151744j(defaultContentDelayProvider, "defaultContentDelayProvider");
        Intrinsics.m151744j(closableAdChecker, "closableAdChecker");
        Intrinsics.m151744j(closeTimerProgressIncrementer, "closeTimerProgressIncrementer");
        this.f150148a = progressIncrementer;
        this.f150149b = adBlockDurationProvider;
        this.f150150c = defaultContentDelayProvider;
        this.f150151d = closableAdChecker;
        this.f150152e = closeTimerProgressIncrementer;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22417s1 m134122a() {
        return this.f150149b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC21285an m134123b() {
        return this.f150151d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C22326qn m134124c() {
        return this.f150152e;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC22718ww m134125d() {
        return this.f150150c;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final rf1 m134126e() {
        return this.f150148a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay1)) {
            return false;
        }
        ay1 ay1Var = (ay1) obj;
        return Intrinsics.m151739e(this.f150148a, ay1Var.f150148a) && Intrinsics.m151739e(this.f150149b, ay1Var.f150149b) && Intrinsics.m151739e(this.f150150c, ay1Var.f150150c) && Intrinsics.m151739e(this.f150151d, ay1Var.f150151d) && Intrinsics.m151739e(this.f150152e, ay1Var.f150152e);
    }

    public final int hashCode() {
        return this.f150152e.hashCode() + ((this.f150151d.hashCode() + ((this.f150150c.hashCode() + ((this.f150149b.hashCode() + (this.f150148a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "TimeProviderContainer(progressIncrementer=" + this.f150148a + ", adBlockDurationProvider=" + this.f150149b + ", defaultContentDelayProvider=" + this.f150150c + ", closableAdChecker=" + this.f150151d + ", closeTimerProgressIncrementer=" + this.f150152e + ")";
    }
}
