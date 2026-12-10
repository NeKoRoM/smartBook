package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22035m2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22577uq f155326a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oi0 f155327b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22349r2 f155328c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21246a4 f155329d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22601v2 f155330e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC22104n2 f155331f;

    /* JADX INFO: renamed from: g */
    private boolean f155332g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m2$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class a implements InterfaceC21387c4 {
        public a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: a */
        public final void mo134698a() {
            if (C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a) == EnumC22286q2.f157053d) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157058i);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: b */
        public final void mo134699b() {
            if (C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a) == EnumC22286q2.f157057h) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157058i);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: c */
        public final void mo134700c() {
            C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157052c);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: d */
        public final void mo134701d() {
            if (C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a) == EnumC22286q2.f157057h) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157058i);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: e */
        public final void mo134702e() {
            if (C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a) == EnumC22286q2.f157058i) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157057h);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: f */
        public final void mo134703f() {
            if (C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a) == EnumC22286q2.f157053d) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157058i);
                C22035m2.this.f155330e.m141860c();
                InterfaceC22104n2 interfaceC22104n2 = C22035m2.this.f155331f;
                if (interfaceC22104n2 != null) {
                    interfaceC22104n2.mo134992b();
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: g */
        public final void mo134704g() {
            EnumC22286q2 enumC22286q2M140220a = C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a);
            if (enumC22286q2M140220a == EnumC22286q2.f157058i || enumC22286q2M140220a == EnumC22286q2.f157057h) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157054e);
                C22035m2.this.f155330e.m141858a();
                InterfaceC22104n2 interfaceC22104n2 = C22035m2.this.f155331f;
                if (interfaceC22104n2 != null) {
                    interfaceC22104n2.mo134994e();
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: h */
        public final void mo134705h() {
            boolean z2 = C22035m2.this.f155332g;
            C22035m2.this.f155332g = false;
            if (EnumC22286q2.f157052c == C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a)) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157053d);
                if (z2) {
                    C22035m2.m138754g(C22035m2.this);
                    return;
                }
                InterfaceC22104n2 interfaceC22104n2 = C22035m2.this.f155331f;
                if (interfaceC22104n2 != null) {
                    interfaceC22104n2.mo134991a();
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: i */
        public final void mo134706i() {
            if (EnumC22286q2.f157052c == C22035m2.this.f155328c.m140220a(C22035m2.this.f155326a)) {
                C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157053d);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: j */
        public final void mo134707j() {
            C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157056g);
            C22035m2.this.f155330e.m141859b();
            InterfaceC22104n2 interfaceC22104n2 = C22035m2.this.f155331f;
            if (interfaceC22104n2 != null) {
                interfaceC22104n2.mo134995g();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21387c4
        /* JADX INFO: renamed from: k */
        public final void mo134708k() {
            C22035m2.this.f155328c.m140221a(C22035m2.this.f155326a, EnumC22286q2.f157056g);
            C22035m2.this.f155330e.m141859b();
            InterfaceC22104n2 interfaceC22104n2 = C22035m2.this.f155331f;
            if (interfaceC22104n2 != null) {
                interfaceC22104n2.mo134995g();
            }
        }
    }

    public C22035m2(@NotNull Context context, @NotNull C22577uq instreamAdBreak, @NotNull zh0 adPlayerController, @NotNull oi0 instreamAdUiElementsManager, @NotNull si0 instreamAdViewsHolderManager, @NotNull C22349r2 adBreakStatusController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(instreamAdBreak, "instreamAdBreak");
        Intrinsics.m151744j(adPlayerController, "adPlayerController");
        Intrinsics.m151744j(instreamAdUiElementsManager, "instreamAdUiElementsManager");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        this.f155326a = instreamAdBreak;
        this.f155327b = instreamAdUiElementsManager;
        this.f155328c = adBreakStatusController;
        this.f155329d = new C21246a4(context, instreamAdBreak, adPlayerController, instreamAdUiElementsManager, instreamAdViewsHolderManager, new a());
        this.f155330e = new C22601v2(context, instreamAdBreak.m141647a());
    }

    /* JADX INFO: renamed from: g */
    public static final void m138754g(C22035m2 c22035m2) {
        if (c22035m2.f155328c.m140220a(c22035m2.f155326a) == EnumC22286q2.f157053d) {
            InterfaceC22104n2 interfaceC22104n2 = c22035m2.f155331f;
            if (interfaceC22104n2 != null) {
                interfaceC22104n2.mo134993d();
            }
            c22035m2.f155329d.m133808d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138755a() {
        int iOrdinal = this.f155328c.m140220a(this.f155326a).ordinal();
        if (iOrdinal == 6 || iOrdinal == 7) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157057h);
            this.f155329d.m133807c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138756a(@Nullable InterfaceC22104n2 interfaceC22104n2) {
        this.f155331f = interfaceC22104n2;
    }

    /* JADX INFO: renamed from: a */
    public final void m138757a(@Nullable yj0 yj0Var) {
        this.f155329d.m133805a(yj0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m138758b() {
        int iOrdinal = this.f155328c.m140220a(this.f155326a).ordinal();
        if (iOrdinal == 1) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133811g();
            this.f155329d.m133804a();
        } else if (iOrdinal == 2) {
            this.f155332g = false;
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133811g();
            this.f155329d.m133804a();
        } else if (iOrdinal == 5) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133804a();
        } else if (iOrdinal == 6 || iOrdinal == 7) {
            this.f155332g = true;
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133811g();
            this.f155329d.m133804a();
        }
        this.f155327b.m139470a();
    }

    /* JADX INFO: renamed from: c */
    public final void m138759c() {
        int iOrdinal = this.f155328c.m140220a(this.f155326a).ordinal();
        if (iOrdinal == 1) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133811g();
        } else if (iOrdinal == 6 || iOrdinal == 7) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157057h);
            this.f155329d.m133807c();
        }
        this.f155327b.m139470a();
    }

    /* JADX INFO: renamed from: d */
    public final void m138760d() {
        if (this.f155328c.m140220a(this.f155326a) == EnumC22286q2.f157051b) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157052c);
            this.f155329d.m133809e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX INFO: renamed from: e */
    public final void m138761e() {
        int iOrdinal = this.f155328c.m140220a(this.f155326a).ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133811g();
            this.f155329d.m133804a();
        } else if (iOrdinal == 5) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133804a();
        } else if (iOrdinal == 6 || iOrdinal == 7) {
            this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157051b);
            this.f155329d.m133811g();
            this.f155329d.m133804a();
        }
        this.f155332g = false;
        this.f155327b.m139470a();
    }

    /* JADX INFO: renamed from: f */
    public final void m138762f() {
        int iOrdinal = this.f155328c.m140220a(this.f155326a).ordinal();
        if (iOrdinal == 0) {
            if (this.f155328c.m140220a(this.f155326a) == EnumC22286q2.f157051b) {
                this.f155328c.m140221a(this.f155326a, EnumC22286q2.f157052c);
                this.f155329d.m133809e();
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 6 || iOrdinal == 7) {
                this.f155329d.m133810f();
                return;
            }
            return;
        }
        if (this.f155328c.m140220a(this.f155326a) == EnumC22286q2.f157053d) {
            InterfaceC22104n2 interfaceC22104n2 = this.f155331f;
            if (interfaceC22104n2 != null) {
                interfaceC22104n2.mo134993d();
            }
            this.f155329d.m133808d();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m138763g() {
        if (this.f155328c.m140220a(this.f155326a) == EnumC22286q2.f157053d) {
            InterfaceC22104n2 interfaceC22104n2 = this.f155331f;
            if (interfaceC22104n2 != null) {
                interfaceC22104n2.mo134993d();
            }
            this.f155329d.m133808d();
        }
    }
}
