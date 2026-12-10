package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.nativeads.C22922g;
import com.yandex.mobile.ads.nativeads.C22924i;
import com.yandex.mobile.ads.nativeads.SliderAdLoadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class cf2 implements InterfaceC22777xr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final SliderAdLoadListener f150960a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cf2$a */
    static final class C21405a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f150962c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21405a(AdRequestError adRequestError) {
            super(0);
            this.f150962c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            cf2.this.f150960a.onSliderAdFailedToLoad(this.f150962c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cf2$b */
    /* JADX INFO: loaded from: classes10.dex */
    static final class C21406b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C22924i f150964c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21406b(C22924i c22924i) {
            super(0);
            this.f150964c = c22924i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            cf2.this.f150960a.onSliderAdLoaded(this.f150964c);
            return Unit.f175455a;
        }
    }

    public cf2(@NotNull SliderAdLoadListener loadListener) {
        Intrinsics.m151744j(loadListener, "loadListener");
        this.f150960a = loadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22777xr
    /* JADX INFO: renamed from: a */
    public final void mo134898a(@NotNull ht1 sliderAd) {
        Intrinsics.m151744j(sliderAd, "sliderAd");
        new CallbackStackTraceMarker(new C21406b(new C22924i(sliderAd, new C22922g())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22777xr
    /* JADX INFO: renamed from: a */
    public final void mo134899a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C21405a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }
}
