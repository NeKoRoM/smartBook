package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22353r5 implements InterfaceC22854yq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21849j8 f157566a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC22854yq f157567b;

    public C22353r5(@NotNull C21849j8 adStartedListener) {
        Intrinsics.m151744j(adStartedListener, "adStartedListener");
        this.f157566a = adStartedListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m140246a(@Nullable ai0 ai0Var) {
        this.f157567b = ai0Var;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: a */
    public final void mo133981a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133981a(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: a */
    public final void mo133982a(@NotNull tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133982a(videoAd, f3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: a */
    public final void mo133983a(@NotNull tj0 videoAd, @NotNull c52 error) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(error, "error");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133983a(videoAd, error);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: b */
    public final void mo133985b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133985b(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: c */
    public final void mo133987c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f157566a.m137700a();
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133987c(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: d */
    public final void mo133988d(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133988d(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: e */
    public final void mo133989e(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133989e(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: f */
    public final void mo133990f(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133990f(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: g */
    public final void mo133991g(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133991g(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: h */
    public final void mo133992h(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133992h(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: i */
    public final void mo133993i(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        InterfaceC22854yq interfaceC22854yq = this.f157567b;
        if (interfaceC22854yq != null) {
            interfaceC22854yq.mo133993i(videoAd);
        }
    }
}
