package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r7 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22358r7 implements InterfaceC22615v7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22544u7 f157578a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22733x7 f157579b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final w32 f157580c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC22615v7 f157581d;

    public C22358r7(@NotNull InterfaceC22544u7 adSectionPlaybackController, @NotNull C22733x7 adSectionStatusController, @NotNull w32 adCreativePlaybackProxyListener) {
        Intrinsics.m151744j(adSectionPlaybackController, "adSectionPlaybackController");
        Intrinsics.m151744j(adSectionStatusController, "adSectionStatusController");
        Intrinsics.m151744j(adCreativePlaybackProxyListener, "adCreativePlaybackProxyListener");
        this.f157578a = adSectionPlaybackController;
        this.f157579b = adSectionStatusController;
        this.f157580c = adCreativePlaybackProxyListener;
        adSectionPlaybackController.mo135061a(this);
        adSectionPlaybackController.mo135062a(adCreativePlaybackProxyListener);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
    /* JADX INFO: renamed from: a */
    public final void mo135854a() {
        this.f157579b.m142672a(EnumC22675w7.f160431f);
        InterfaceC22615v7 interfaceC22615v7 = this.f157581d;
        if (interfaceC22615v7 != null) {
            interfaceC22615v7.mo135854a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140259a(@Nullable InterfaceC22615v7 interfaceC22615v7) {
        this.f157581d = interfaceC22615v7;
    }

    /* JADX INFO: renamed from: a */
    public final void m140260a(@Nullable yj0 yj0Var) {
        this.f157580c.m142294a(yj0Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
    /* JADX INFO: renamed from: b */
    public final void mo135855b() {
        this.f157579b.m142672a(EnumC22675w7.f160428c);
        InterfaceC22615v7 interfaceC22615v7 = this.f157581d;
        if (interfaceC22615v7 != null) {
            interfaceC22615v7.mo135855b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
    /* JADX INFO: renamed from: c */
    public final void mo135856c() {
        this.f157579b.m142672a(EnumC22675w7.f160430e);
        InterfaceC22615v7 interfaceC22615v7 = this.f157581d;
        if (interfaceC22615v7 != null) {
            interfaceC22615v7.mo135856c();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m140261d() {
        int iOrdinal = this.f157579b.m142671a().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            this.f157578a.mo135063c();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m140262e() {
        int iOrdinal = this.f157579b.m142671a().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            this.f157578a.mo135064f();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m140263f() {
        InterfaceC22615v7 interfaceC22615v7;
        int iOrdinal = this.f157579b.m142671a().ordinal();
        if (iOrdinal == 0) {
            this.f157578a.prepare();
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 4 && (interfaceC22615v7 = this.f157581d) != null) {
                interfaceC22615v7.mo135854a();
                return;
            }
            return;
        }
        InterfaceC22615v7 interfaceC22615v8 = this.f157581d;
        if (interfaceC22615v8 != null) {
            interfaceC22615v8.mo135855b();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m140264g() {
        InterfaceC22615v7 interfaceC22615v7;
        int iOrdinal = this.f157579b.m142671a().ordinal();
        if (iOrdinal == 0) {
            this.f157578a.prepare();
            return;
        }
        if (iOrdinal == 2) {
            this.f157578a.resume();
            return;
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 4 && (interfaceC22615v7 = this.f157581d) != null) {
                interfaceC22615v7.mo135854a();
                return;
            }
            return;
        }
        InterfaceC22615v7 interfaceC22615v8 = this.f157581d;
        if (interfaceC22615v8 != null) {
            interfaceC22615v8.mo135856c();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m140265h() {
        InterfaceC22615v7 interfaceC22615v7;
        int iOrdinal = this.f157579b.m142671a().ordinal();
        if (iOrdinal == 0) {
            this.f157578a.prepare();
            return;
        }
        if (iOrdinal == 1) {
            this.f157579b.m142672a(EnumC22675w7.f160429d);
            this.f157578a.start();
            return;
        }
        if (iOrdinal == 2) {
            this.f157578a.resume();
            return;
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 4 && (interfaceC22615v7 = this.f157581d) != null) {
                interfaceC22615v7.mo135854a();
                return;
            }
            return;
        }
        InterfaceC22615v7 interfaceC22615v8 = this.f157581d;
        if (interfaceC22615v8 != null) {
            interfaceC22615v8.mo135856c();
        }
    }
}
