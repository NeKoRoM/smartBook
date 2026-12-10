package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ProgressBar;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class kf1 implements InterfaceC21743hn {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f154632a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ProgressBar f154633b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21559en f154634c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22197on f154635d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final InterfaceC22269pt f154636e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final rf1 f154637f;

    /* JADX INFO: renamed from: g */
    private final long f154638g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final oa1 f154639h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final qa1 f154640i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final gy1 f154641j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kf1$a */
    private static final class C21929a implements gy1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22197on f154642a;

        /* JADX INFO: renamed from: b */
        private final long f154643b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final WeakReference<ProgressBar> f154644c;

        public C21929a(@NotNull ProgressBar progressView, @NotNull C22197on closeProgressAppearanceController, long j3) {
            Intrinsics.m151744j(progressView, "progressView");
            Intrinsics.m151744j(closeProgressAppearanceController, "closeProgressAppearanceController");
            this.f154642a = closeProgressAppearanceController;
            this.f154643b = j3;
            this.f154644c = new WeakReference<>(progressView);
        }

        @Override // com.yandex.mobile.ads.impl.gy1
        /* JADX INFO: renamed from: a */
        public final void mo136858a(long j3, long j4) {
            ProgressBar progressBar = this.f154644c.get();
            if (progressBar != null) {
                C22197on c22197on = this.f154642a;
                long j5 = this.f154643b;
                c22197on.m139496a(progressBar, j5, j5 - j3);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kf1$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class C21930b implements qa1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC21559en f154645a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final InterfaceC22269pt f154646b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final WeakReference<View> f154647c;

        public C21930b(@NotNull View closeView, @NotNull u10 closeAppearanceController, @NotNull InterfaceC22269pt debugEventsReporter) {
            Intrinsics.m151744j(closeView, "closeView");
            Intrinsics.m151744j(closeAppearanceController, "closeAppearanceController");
            Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
            this.f154645a = closeAppearanceController;
            this.f154646b = debugEventsReporter;
            this.f154647c = new WeakReference<>(closeView);
        }

        @Override // com.yandex.mobile.ads.impl.qa1
        /* JADX INFO: renamed from: a */
        public final void mo136581a() {
            View view = this.f154647c.get();
            if (view != null) {
                this.f154645a.mo135309b(view);
                this.f154646b.mo139862a(EnumC22209ot.f156459e);
            }
        }
    }

    public kf1(@NotNull View closeButton, @NotNull ProgressBar closeProgressView, @NotNull u10 closeAppearanceController, @NotNull C22197on closeProgressAppearanceController, @NotNull InterfaceC22269pt debugEventsReporter, @NotNull rf1 progressIncrementer, long j3) {
        Intrinsics.m151744j(closeButton, "closeButton");
        Intrinsics.m151744j(closeProgressView, "closeProgressView");
        Intrinsics.m151744j(closeAppearanceController, "closeAppearanceController");
        Intrinsics.m151744j(closeProgressAppearanceController, "closeProgressAppearanceController");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        Intrinsics.m151744j(progressIncrementer, "progressIncrementer");
        this.f154632a = closeButton;
        this.f154633b = closeProgressView;
        this.f154634c = closeAppearanceController;
        this.f154635d = closeProgressAppearanceController;
        this.f154636e = debugEventsReporter;
        this.f154637f = progressIncrementer;
        this.f154638g = j3;
        int i3 = oa1.f156222a;
        this.f154639h = oa1.C22172a.m139398a(true);
        this.f154640i = new C21930b(mo137067d(), closeAppearanceController, debugEventsReporter);
        this.f154641j = new C21929a(closeProgressView, closeProgressAppearanceController, j3);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: a */
    public final void mo137063a() {
        this.f154639h.resume();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: a */
    public final void mo137064a(boolean z2) {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: b */
    public final void mo137065b() {
        this.f154639h.pause();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: c */
    public final void mo137066c() {
        C22197on c22197on = this.f154635d;
        ProgressBar progressBar = this.f154633b;
        int i3 = (int) this.f154638g;
        int iM140300a = (int) this.f154637f.m140300a();
        c22197on.getClass();
        Intrinsics.m151744j(progressBar, "progressBar");
        progressBar.setMax(i3);
        progressBar.setVisibility(0);
        progressBar.setProgress(iM140300a);
        long jMax = Math.max(0L, this.f154638g - this.f154637f.m140300a());
        if (jMax != 0) {
            this.f154634c.mo135308a(this.f154632a);
            this.f154639h.mo139397a(this.f154641j);
            this.f154639h.mo139396a(jMax, this.f154640i);
            this.f154636e.mo139862a(EnumC22209ot.f156458d);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    @NotNull
    /* JADX INFO: renamed from: d */
    public final View mo137067d() {
        return this.f154632a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    public final void invalidate() {
        this.f154639h.invalidate();
    }
}
