package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C21246a4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22577uq f149777a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oi0 f149778b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21387c4 f149779c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final oj0 f149780d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22540u3 f149781e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final w32 f149782f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C22872z3 f149783g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22808y3 f149784h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final we1 f149785i;

    /* JADX INFO: renamed from: j */
    private boolean f149786j;

    /* JADX INFO: renamed from: k */
    private boolean f149787k;

    /* JADX INFO: renamed from: l */
    private boolean f149788l;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a4$a */
    /* JADX INFO: loaded from: classes4.dex */
    final class a implements InterfaceC22653vs {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC21387c4 f149789a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21246a4 f149790b;

        public a(C21246a4 c21246a4, @NotNull InterfaceC21387c4 adGroupPlaybackListener) {
            Intrinsics.m151744j(adGroupPlaybackListener, "adGroupPlaybackListener");
            this.f149790b = c21246a4;
            this.f149789a = adGroupPlaybackListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m133812a(C21246a4 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.f149779c.mo134704g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final void m133813b(C21246a4 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.f149779c.mo134708k();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m133814c(C21246a4 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.f149779c.mo134707j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m133815d(C21246a4 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.f149779c.mo134704g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final void m133816e(C21246a4 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.f149779c.mo134704g();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: a */
        public final void mo133822a(@NotNull i42<tj0> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            if (this.f149790b.f149780d.m139484e()) {
                this.f149790b.f149783g.m143491c();
                this.f149790b.f149781e.m141344a();
            }
            final C21246a4 c21246a4 = this.f149790b;
            Runnable runnable = new Runnable() { // from class: com.yandex.mobile.ads.impl.bh2
                @Override // java.lang.Runnable
                public final void run() {
                    C21246a4.a.m133815d(c21246a4);
                }
            };
            if (this.f149790b.f149781e.m141348e() != null) {
                this.f149790b.f149784h.m143075a();
            } else {
                this.f149790b.f149778b.m139470a();
                runnable.run();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: a */
        public final void mo133823a(@NotNull i42<tj0> videoAdInfo, @NotNull c52 videoAdPlayerError) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            Intrinsics.m151744j(videoAdPlayerError, "videoAdPlayerError");
            C21450d4 c21450d4M141343a = this.f149790b.f149781e.m141343a(videoAdInfo);
            v52 v52VarM135222b = c21450d4M141343a != null ? c21450d4M141343a.m135222b() : null;
            if ((v52VarM135222b != null ? v52VarM135222b.m141913a() : null) == u52.f159132k) {
                this.f149790b.f149783g.m143491c();
                final C21246a4 c21246a4 = this.f149790b;
                Runnable runnable = new Runnable() { // from class: com.yandex.mobile.ads.impl.eh2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C21246a4.a.m133813b(c21246a4);
                    }
                };
                this.f149790b.f149778b.m139470a();
                runnable.run();
                return;
            }
            final C21246a4 c21246a5 = this.f149790b;
            Runnable runnable2 = new Runnable() { // from class: com.yandex.mobile.ads.impl.fh2
                @Override // java.lang.Runnable
                public final void run() {
                    C21246a4.a.m133814c(c21246a5);
                }
            };
            if (this.f149790b.f149781e.m141348e() != null) {
                this.f149790b.f149784h.m143075a();
            } else {
                this.f149790b.f149778b.m139470a();
                runnable2.run();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: b */
        public final void mo133824b(@NotNull i42<tj0> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            this.f149789a.mo134702e();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: c */
        public final void mo133825c(@NotNull i42<tj0> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            if (!this.f149790b.f149787k) {
                this.f149790b.f149787k = true;
                this.f149789a.mo134703f();
            }
            this.f149790b.f149786j = false;
            C21246a4.m133791a(this.f149790b);
            this.f149789a.mo134698a();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: d */
        public final void mo133826d(@NotNull i42<tj0> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            if (!this.f149790b.f149788l) {
                this.f149790b.f149788l = true;
                this.f149789a.mo134705h();
            }
            this.f149789a.mo134706i();
            if (this.f149790b.f149786j) {
                this.f149790b.f149786j = false;
                this.f149790b.m133808d();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: e */
        public final void mo133827e(@NotNull i42<tj0> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            if (this.f149790b.f149781e.m141348e() != null) {
                this.f149790b.f149778b.m139470a();
                return;
            }
            final C21246a4 c21246a4 = this.f149790b;
            Runnable runnable = new Runnable() { // from class: com.yandex.mobile.ads.impl.ch2
                @Override // java.lang.Runnable
                public final void run() {
                    C21246a4.a.m133816e(c21246a4);
                }
            };
            this.f149790b.f149778b.m139470a();
            runnable.run();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: f */
        public final void mo133828f(@NotNull i42<tj0> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            this.f149789a.mo134701d();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22653vs
        /* JADX INFO: renamed from: g */
        public final void mo133829g(@NotNull i42<tj0> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
            final C21246a4 c21246a4 = this.f149790b;
            Runnable runnable = new Runnable() { // from class: com.yandex.mobile.ads.impl.dh2
                @Override // java.lang.Runnable
                public final void run() {
                    C21246a4.a.m133812a(c21246a4);
                }
            };
            if (this.f149790b.f149781e.m141348e() != null) {
                this.f149790b.f149784h.m143075a();
            } else {
                this.f149790b.f149778b.m139470a();
                runnable.run();
            }
        }
    }

    public C21246a4(@NotNull Context context, @NotNull C22577uq coreInstreamAdBreak, @NotNull zh0 adPlayerController, @NotNull oi0 uiElementsManager, @NotNull si0 adViewsHolderManager, @NotNull InterfaceC21387c4 adGroupPlaybackEventsListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(adPlayerController, "adPlayerController");
        Intrinsics.m151744j(uiElementsManager, "uiElementsManager");
        Intrinsics.m151744j(adViewsHolderManager, "adViewsHolderManager");
        Intrinsics.m151744j(adGroupPlaybackEventsListener, "adGroupPlaybackEventsListener");
        this.f149777a = coreInstreamAdBreak;
        this.f149778b = uiElementsManager;
        this.f149779c = adGroupPlaybackEventsListener;
        int i3 = oj0.f156346f;
        this.f149780d = oj0.C22192a.m139485a();
        we1 we1Var = new we1(context);
        this.f149785i = we1Var;
        w32 w32Var = new w32();
        this.f149782f = w32Var;
        C21309b4 c21309b4 = new C21309b4(new C21712h3(uiElementsManager, w32Var), new a(this, adGroupPlaybackEventsListener));
        C22540u3 c22540u3M141868a = new C22602v3(context, coreInstreamAdBreak, adPlayerController, we1Var, adViewsHolderManager, c21309b4).m141868a();
        this.f149781e = c22540u3M141868a;
        c21309b4.m134184a(c22540u3M141868a);
        this.f149783g = new C22872z3(c22540u3M141868a);
        this.f149784h = new C22808y3(c22540u3M141868a, uiElementsManager, adGroupPlaybackEventsListener, this);
    }

    /* JADX INFO: renamed from: a */
    public static final void m133791a(C21246a4 c21246a4) {
        i42<tj0> i42VarM141345b = c21246a4.f149781e.m141345b();
        n82 n82VarM141347d = c21246a4.f149781e.m141347d();
        if (i42VarM141345b == null || n82VarM141347d == null) {
            dl0.m135497b(new Object[0]);
        } else {
            c21246a4.f149778b.m139472a(c21246a4.f149777a, i42VarM141345b, n82VarM141347d, c21246a4.f149782f, c21246a4.f149785i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m133804a() {
        rj0 rj0VarM141346c = this.f149781e.m141346c();
        if (rj0VarM141346c != null) {
            rj0VarM141346c.m140344a();
        }
        this.f149783g.m143489a();
        this.f149786j = false;
        this.f149788l = false;
        this.f149787k = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m133805a(@Nullable yj0 yj0Var) {
        this.f149782f.m142294a(yj0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m133806b() {
        this.f149786j = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m133807c() {
        Unit unit;
        rj0 rj0VarM141346c = this.f149781e.m141346c();
        if (rj0VarM141346c != null) {
            rj0VarM141346c.m140345b();
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            dl0.m135497b(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m133808d() {
        Unit unit;
        rj0 rj0VarM141346c = this.f149781e.m141346c();
        if (rj0VarM141346c != null) {
            this.f149786j = false;
            rj0VarM141346c.m140346c();
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            dl0.m135497b(new Object[0]);
        }
        this.f149783g.m143490b();
    }

    /* JADX INFO: renamed from: e */
    public final void m133809e() {
        Unit unit;
        rj0 rj0VarM141346c = this.f149781e.m141346c();
        if (rj0VarM141346c != null) {
            rj0VarM141346c.m140347d();
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            dl0.m135497b(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m133810f() {
        Unit unit;
        i42<tj0> i42VarM141345b = this.f149781e.m141345b();
        n82 n82VarM141347d = this.f149781e.m141347d();
        if (i42VarM141345b == null || n82VarM141347d == null) {
            dl0.m135497b(new Object[0]);
        } else {
            this.f149778b.m139472a(this.f149777a, i42VarM141345b, n82VarM141347d, this.f149782f, this.f149785i);
        }
        rj0 rj0VarM141346c = this.f149781e.m141346c();
        if (rj0VarM141346c != null) {
            rj0VarM141346c.m140349f();
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            dl0.m135497b(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m133811g() {
        Unit unit;
        rj0 rj0VarM141346c = this.f149781e.m141346c();
        if (rj0VarM141346c != null) {
            rj0VarM141346c.m140350g();
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            dl0.m135497b(new Object[0]);
        }
        this.f149783g.m143491c();
    }
}
