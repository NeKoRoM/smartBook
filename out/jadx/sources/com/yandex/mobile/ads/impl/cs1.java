package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class cs1 implements InterfaceC22544u7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22035m2 f151130a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC22615v7 f151131b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cs1$a */
    /* JADX INFO: loaded from: classes8.dex */
    private final class C21430a implements InterfaceC22104n2 {
        public C21430a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: a */
        public final void mo134991a() {
            InterfaceC22615v7 interfaceC22615v7 = cs1.this.f151131b;
            if (interfaceC22615v7 != null) {
                interfaceC22615v7.mo135855b();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: b */
        public final void mo134992b() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: d */
        public final void mo134993d() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: e */
        public final void mo134994e() {
            InterfaceC22615v7 interfaceC22615v7 = cs1.this.f151131b;
            if (interfaceC22615v7 != null) {
                interfaceC22615v7.mo135856c();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: g */
        public final void mo134995g() {
            InterfaceC22615v7 interfaceC22615v7 = cs1.this.f151131b;
            if (interfaceC22615v7 != null) {
                interfaceC22615v7.mo135854a();
            }
        }
    }

    @JvmOverloads
    public cs1(@NotNull Context context, @NotNull C22577uq adBreak, @NotNull zh0 instreamAdPlayerController, @NotNull oi0 interfaceElementsManager, @NotNull si0 instreamAdViewsHolderManager, @NotNull C22349r2 adBreakStatusController, @NotNull C22035m2 adBreakPlaybackController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(interfaceElementsManager, "interfaceElementsManager");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        Intrinsics.m151744j(adBreakPlaybackController, "adBreakPlaybackController");
        this.f151130a = adBreakPlaybackController;
        adBreakPlaybackController.m138756a(new C21430a());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: a */
    public final void mo135061a(@Nullable InterfaceC22615v7 interfaceC22615v7) {
        this.f151131b = interfaceC22615v7;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: a */
    public final void mo135062a(@Nullable yj0 yj0Var) {
        this.f151130a.m138757a(yj0Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: c */
    public final void mo135063c() {
        this.f151130a.m138758b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: f */
    public final void mo135064f() {
        this.f151130a.m138759c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    public final void prepare() {
        this.f151130a.m138760d();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    public final void resume() {
        this.f151130a.m138762f();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    public final void start() {
        this.f151130a.m138763g();
    }
}
