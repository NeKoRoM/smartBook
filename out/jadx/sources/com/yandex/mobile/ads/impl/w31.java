package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w31 implements y80 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sf1 f160406a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oa1 f160407b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final rf1 f160408c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC22417s1 f160409d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final InterfaceC22718ww f160410e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w31$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class C22671a implements qa1, gy1 {
        public C22671a() {
        }

        @Override // com.yandex.mobile.ads.impl.qa1
        /* JADX INFO: renamed from: a */
        public final void mo136581a() {
            w31.this.f160406a.mo135875a();
        }

        @Override // com.yandex.mobile.ads.impl.gy1
        /* JADX INFO: renamed from: a */
        public final void mo136858a(long j3, long j4) {
            long jM140300a = w31.this.f160408c.m140300a() + (w31.this.f160410e.mo135234a() - j3);
            w31.this.f160406a.mo135876a(w31.this.f160409d.mo133841a(), jM140300a);
        }
    }

    @JvmOverloads
    public w31(@NotNull sf1 progressListener, @NotNull ay1 timeProviderContainer, @NotNull oa1 pausableTimer, @NotNull rf1 progressIncrementer, @NotNull InterfaceC22417s1 adBlockDurationProvider, @NotNull InterfaceC22718ww defaultContentDelayProvider) {
        Intrinsics.m151744j(progressListener, "progressListener");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(pausableTimer, "pausableTimer");
        Intrinsics.m151744j(progressIncrementer, "progressIncrementer");
        Intrinsics.m151744j(adBlockDurationProvider, "adBlockDurationProvider");
        Intrinsics.m151744j(defaultContentDelayProvider, "defaultContentDelayProvider");
        this.f160406a = progressListener;
        this.f160407b = pausableTimer;
        this.f160408c = progressIncrementer;
        this.f160409d = adBlockDurationProvider;
        this.f160410e = defaultContentDelayProvider;
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f160407b.invalidate();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
        this.f160407b.pause();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
        this.f160407b.resume();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        C22671a c22671a = new C22671a();
        this.f160407b.mo139396a(this.f160410e.mo135234a(), c22671a);
        this.f160407b.mo139397a(c22671a);
    }
}
