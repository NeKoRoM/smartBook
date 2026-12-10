package com.yandex.mobile.ads.impl;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vw */
/* JADX INFO: loaded from: classes3.dex */
public final class C22659vw implements InterfaceC21743hn {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f160327a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21559en f160328b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22269pt f160329c;

    /* JADX INFO: renamed from: d */
    private final long f160330d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22326qn f160331e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final oa1 f160332f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vw$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class a implements qa1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC21559en f160333a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final InterfaceC22269pt f160334b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final WeakReference<View> f160335c;

        public a(@NotNull View view, @NotNull InterfaceC21559en closeAppearanceController, @NotNull InterfaceC22269pt debugEventsReporter) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(closeAppearanceController, "closeAppearanceController");
            Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
            this.f160333a = closeAppearanceController;
            this.f160334b = debugEventsReporter;
            this.f160335c = new WeakReference<>(view);
        }

        @Override // com.yandex.mobile.ads.impl.qa1
        /* JADX INFO: renamed from: a */
        public final void mo136581a() {
            View view = this.f160335c.get();
            if (view != null) {
                this.f160333a.mo135309b(view);
                this.f160334b.mo139862a(EnumC22209ot.f156459e);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C22659vw(View view, InterfaceC21559en interfaceC21559en, InterfaceC22269pt interfaceC22269pt, long j3, C22326qn c22326qn) {
        this(view, interfaceC21559en, interfaceC22269pt, j3, c22326qn, oa1.C22172a.m139398a(true));
        int i3 = oa1.f156222a;
    }

    public C22659vw(@NotNull View closeButton, @NotNull InterfaceC21559en closeAppearanceController, @NotNull InterfaceC22269pt debugEventsReporter, long j3, @NotNull C22326qn closeTimerProgressIncrementer, @NotNull oa1 pausableTimer) {
        Intrinsics.m151744j(closeButton, "closeButton");
        Intrinsics.m151744j(closeAppearanceController, "closeAppearanceController");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        Intrinsics.m151744j(closeTimerProgressIncrementer, "closeTimerProgressIncrementer");
        Intrinsics.m151744j(pausableTimer, "pausableTimer");
        this.f160327a = closeButton;
        this.f160328b = closeAppearanceController;
        this.f160329c = debugEventsReporter;
        this.f160330d = j3;
        this.f160331e = closeTimerProgressIncrementer;
        this.f160332f = pausableTimer;
        closeAppearanceController.mo135308a(mo137067d());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: a */
    public final void mo137063a() {
        this.f160332f.resume();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: a */
    public final void mo137064a(boolean z2) {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: b */
    public final void mo137065b() {
        this.f160332f.pause();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: c */
    public final void mo137066c() {
        a aVar = new a(this.f160327a, this.f160328b, this.f160329c);
        long jMax = (long) Math.max(0.0d, this.f160330d - this.f160331e.m140099a());
        if (jMax == 0) {
            this.f160328b.mo135309b(this.f160327a);
            return;
        }
        this.f160332f.mo139397a(this.f160331e);
        this.f160332f.mo139396a(jMax, aVar);
        this.f160329c.mo139862a(EnumC22209ot.f156458d);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    @NotNull
    /* JADX INFO: renamed from: d */
    public final View mo137067d() {
        return this.f160327a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    public final void invalidate() {
        this.f160332f.invalidate();
    }
}
