package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class ek0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zh0 f151991a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i72 f151992b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final w32 f151993c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21555c f151994d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21553a f151995e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C21554b f151996f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final e72 f151997g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22487t7 f151998h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private C22358r7 f151999i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private fk0 f152000j;

    /* JADX INFO: renamed from: k */
    private boolean f152001k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ek0$a */
    /* JADX INFO: loaded from: classes5.dex */
    private final class C21553a implements InterfaceC22615v7 {
        public C21553a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: a */
        public final void mo135854a() {
            ek0.this.m135848e();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: b */
        public final void mo135855b() {
            ek0.m135841g(ek0.this);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: c */
        public final void mo135856c() {
            ek0.m135839e(ek0.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ek0$b */
    /* JADX INFO: loaded from: classes6.dex */
    private final class C21554b implements InterfaceC22615v7 {
        public C21554b() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: a */
        public final void mo135854a() {
            ek0.m135837c(ek0.this);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: b */
        public final void mo135855b() {
            ek0.m135841g(ek0.this);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: c */
        public final void mo135856c() {
            ek0.m135837c(ek0.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ek0$c */
    /* JADX INFO: loaded from: classes10.dex */
    private final class C21555c implements InterfaceC22615v7 {
        public C21555c() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: a */
        public final void mo135854a() {
            ek0.this.f152001k = false;
            ek0.m135838d(ek0.this);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: b */
        public final void mo135855b() {
            boolean z2 = ek0.this.f152001k;
            ek0.this.f152001k = false;
            if (z2) {
                ek0.m135841g(ek0.this);
                return;
            }
            fk0 fk0Var = ek0.this.f152000j;
            if (fk0Var != null) {
                fk0Var.onInstreamAdPrepared();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22615v7
        /* JADX INFO: renamed from: c */
        public final void mo135856c() {
            ek0.m135838d(ek0.this);
        }
    }

    public /* synthetic */ ek0(Context context, lo1 lo1Var, C22458sq c22458sq, zh0 zh0Var, si0 si0Var, i72 i72Var) {
        this(context, lo1Var, c22458sq, zh0Var, si0Var, i72Var, new f72(), new w32());
    }

    public ek0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22458sq instreamVideoAd, @NotNull zh0 instreamAdPlayerController, @NotNull si0 instreamAdViewsHolderManager, @NotNull i72 videoPlayerController, @NotNull f72 videoPlaybackControllerFactory, @NotNull w32 videoAdCreativePlaybackProxyListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(videoPlaybackControllerFactory, "videoPlaybackControllerFactory");
        Intrinsics.m151744j(videoAdCreativePlaybackProxyListener, "videoAdCreativePlaybackProxyListener");
        this.f151991a = instreamAdPlayerController;
        this.f151992b = videoPlayerController;
        this.f151993c = videoAdCreativePlaybackProxyListener;
        this.f151994d = new C21555c();
        this.f151995e = new C21553a();
        this.f151996f = new C21554b();
        videoPlaybackControllerFactory.getClass();
        e72 e72VarM136109a = f72.m136109a(videoPlayerController, this);
        this.f151997g = e72VarM136109a;
        this.f151998h = new C22487t7(context, sdkEnvironmentModule, instreamVideoAd, instreamAdPlayerController, instreamAdViewsHolderManager, videoPlayerController, e72VarM136109a, videoAdCreativePlaybackProxyListener);
    }

    /* JADX INFO: renamed from: c */
    public static final void m135837c(ek0 ek0Var) {
        fk0 fk0Var = ek0Var.f152000j;
        if (fk0Var != null) {
            fk0Var.mo136205a();
        }
        ek0Var.f151992b.m137376h();
        ek0Var.f151991a.m143565b();
    }

    /* JADX INFO: renamed from: d */
    public static final void m135838d(ek0 ek0Var) {
        C22358r7 c22358r7M141024a = ek0Var.f151998h.m141024a();
        ek0Var.f151999i = c22358r7M141024a;
        c22358r7M141024a.m140259a(ek0Var.f151995e);
        C22358r7 c22358r7 = ek0Var.f151999i;
        if (c22358r7 != null) {
            c22358r7.m140263f();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m135839e(ek0 ek0Var) {
        C22358r7 c22358r7M141025b = ek0Var.f151998h.m141025b();
        ek0Var.f151999i = c22358r7M141025b;
        if (c22358r7M141025b != null) {
            c22358r7M141025b.m140259a(ek0Var.f151996f);
            C22358r7 c22358r7 = ek0Var.f151999i;
            if (c22358r7 != null) {
                c22358r7.m140263f();
                return;
            }
            return;
        }
        fk0 fk0Var = ek0Var.f152000j;
        if (fk0Var != null) {
            fk0Var.mo136205a();
        }
        ek0Var.f151992b.m137376h();
        ek0Var.f151991a.m143565b();
    }

    /* JADX INFO: renamed from: g */
    public static final void m135841g(ek0 ek0Var) {
        C22358r7 c22358r7 = ek0Var.f151999i;
        if (c22358r7 != null) {
            c22358r7.m140265h();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135842a() {
        this.f151997g.m135715a();
    }

    /* JADX INFO: renamed from: a */
    public final void m135843a(@Nullable fk0 fk0Var) {
        this.f152000j = fk0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m135844a(@Nullable C22641vo c22641vo) {
        this.f151993c.m142294a(c22641vo);
    }

    /* JADX INFO: renamed from: b */
    public final void m135845b() {
        C22358r7 c22358r7 = this.f151999i;
        if (c22358r7 != null) {
            c22358r7.m140264g();
            return;
        }
        fk0 fk0Var = this.f152000j;
        if (fk0Var != null) {
            fk0Var.mo136205a();
        }
        this.f151992b.m137376h();
        this.f151991a.m143565b();
    }

    /* JADX INFO: renamed from: c */
    public final void m135846c() {
        C22358r7 c22358r7 = this.f151999i;
        if (c22358r7 != null) {
            c22358r7.m140261d();
        }
        this.f151991a.m143565b();
    }

    /* JADX INFO: renamed from: d */
    public final void m135847d() {
        m135846c();
        this.f151992b.m137376h();
        this.f151997g.m135717b();
    }

    /* JADX INFO: renamed from: e */
    public final void m135848e() {
        fk0 fk0Var = this.f152000j;
        if (fk0Var != null) {
            fk0Var.mo136206b();
        }
        this.f151992b.m137376h();
        this.f151991a.m143565b();
    }

    /* JADX INFO: renamed from: f */
    public final void m135849f() {
        if (this.f151999i != null) {
            this.f151997g.m135718c();
            C22358r7 c22358r7 = this.f151999i;
            if (c22358r7 != null) {
                c22358r7.m140265h();
                return;
            }
            return;
        }
        C22358r7 c22358r7M141026c = this.f151998h.m141026c();
        this.f151999i = c22358r7M141026c;
        if (c22358r7M141026c != null) {
            c22358r7M141026c.m140259a(this.f151994d);
            this.f151997g.m135718c();
            this.f152001k = true;
            C22358r7 c22358r8 = this.f151999i;
            if (c22358r8 != null) {
                c22358r8.m140263f();
                return;
            }
            return;
        }
        C22358r7 c22358r7M141024a = this.f151998h.m141024a();
        this.f151999i = c22358r7M141024a;
        c22358r7M141024a.m140259a(this.f151995e);
        C22358r7 c22358r9 = this.f151999i;
        if (c22358r9 != null) {
            c22358r9.m140263f();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m135850g() {
        this.f151992b.m137369a(this.f151997g);
        this.f151997g.m135719d();
    }

    /* JADX INFO: renamed from: h */
    public final void m135851h() {
        if (this.f151999i != null) {
            fk0 fk0Var = this.f152000j;
            if (fk0Var != null) {
                fk0Var.onInstreamAdPrepared();
                return;
            }
            return;
        }
        C22358r7 c22358r7M141026c = this.f151998h.m141026c();
        this.f151999i = c22358r7M141026c;
        if (c22358r7M141026c == null) {
            fk0 fk0Var2 = this.f152000j;
            if (fk0Var2 != null) {
                fk0Var2.onInstreamAdPrepared();
                return;
            }
            return;
        }
        c22358r7M141026c.m140259a(this.f151994d);
        this.f152001k = false;
        C22358r7 c22358r7 = this.f151999i;
        if (c22358r7 != null) {
            c22358r7.m140263f();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m135852i() {
        C22358r7 c22358r7 = this.f151999i;
        if (c22358r7 != null) {
            c22358r7.m140264g();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m135853j() {
        this.f151997g.m135721f();
        C22358r7 c22358r7 = this.f151999i;
        if (c22358r7 != null) {
            c22358r7.m140262e();
        }
    }
}
