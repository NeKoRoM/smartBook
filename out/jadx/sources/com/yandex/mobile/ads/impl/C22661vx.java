package com.yandex.mobile.ads.impl;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vx */
/* JADX INFO: loaded from: classes6.dex */
public final class C22661vx {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ KProperty<Object>[] f160341e = {C22170o9.m139387a(C22661vx.class, "weakSkipButton", "getWeakSkipButton()Landroid/view/View;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rs1 f160342a;

    /* JADX INFO: renamed from: b */
    private final long f160343b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final oa1 f160344c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vh1 f160345d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vx$a */
    private static final class a implements qa1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final rs1 f160346a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final WeakReference<View> f160347b;

        public a(@NotNull View view, @NotNull rs1 skipAppearanceController) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(skipAppearanceController, "skipAppearanceController");
            this.f160346a = skipAppearanceController;
            this.f160347b = new WeakReference<>(view);
        }

        @Override // com.yandex.mobile.ads.impl.qa1
        /* JADX INFO: renamed from: a */
        public final void mo136581a() {
            View view = this.f160347b.get();
            if (view != null) {
                this.f160346a.mo137721b(view);
            }
        }
    }

    public C22661vx(@NotNull View skipButton, @NotNull rs1 skipAppearanceController, long j3, @NotNull oa1 pausableTimer) {
        Intrinsics.m151744j(skipButton, "skipButton");
        Intrinsics.m151744j(skipAppearanceController, "skipAppearanceController");
        Intrinsics.m151744j(pausableTimer, "pausableTimer");
        this.f160342a = skipAppearanceController;
        this.f160343b = j3;
        this.f160344c = pausableTimer;
        this.f160345d = wh1.m142438a(skipButton);
        skipAppearanceController.mo137720a(skipButton);
    }

    /* JADX INFO: renamed from: a */
    public final void m142259a() {
        this.f160344c.invalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m142260b() {
        View view = (View) this.f160345d.getValue(this, f160341e[0]);
        if (view != null) {
            a aVar = new a(view, this.f160342a);
            long j3 = this.f160343b;
            if (j3 == 0) {
                this.f160342a.mo137721b(view);
            } else {
                this.f160344c.mo139396a(j3, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m142261c() {
        this.f160344c.pause();
    }

    /* JADX INFO: renamed from: d */
    public final void m142262d() {
        this.f160344c.resume();
    }
}
